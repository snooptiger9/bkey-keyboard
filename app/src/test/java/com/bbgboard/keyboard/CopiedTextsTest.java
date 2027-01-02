package com.bbgboard.keyboard;

import static org.junit.Assert.assertEquals;
import static org.robolectric.Shadows.shadowOf;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.inputmethodservice.InputMethodService;
import android.os.Looper;
import android.text.InputType;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.TextView;

import java.lang.reflect.Field;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

/** The last two copied texts in the suggestion bar, and the Undo card in its own side slot. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class CopiedTextsTest {

    private BlackBerryImeService ime;
    private EditText field;
    private int reportedSel;

    @Before
    public void setUp() throws Exception {
        start(KeyboardPreferences.LANG_EN);
    }

    private void start(String... langs) throws Exception {
        Context ctx = RuntimeEnvironment.getApplication();
        KeyboardPreferences prefs = new KeyboardPreferences(ctx);
        prefs.setEnabledLanguages(Arrays.asList(langs));
        // Auto-correct is off by default; these tests check it too.
        ctx.getSharedPreferences("bb_keyboard_settings_v7", Context.MODE_PRIVATE).edit()
                .putBoolean("auto_correct_enabled", true).commit();
        ime = Robolectric.buildService(BlackBerryImeService.class).create().get();
        ime.onCreateInputView();
        openField();
    }

    private void openField() throws Exception {
        field = new EditText(RuntimeEnvironment.getApplication());
        EditorInfo ei = new EditorInfo();
        ei.inputType = InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_AUTO_CORRECT;
        ei.imeOptions = EditorInfo.IME_ACTION_SEND;
        InputConnection ic = field.onCreateInputConnection(ei);
        ei.initialSelStart = 0;
        ei.initialSelEnd = 0;
        setConnection(ic);
        ime.onStartInput(ei, false);
        ime.onStartInputView(ei, false);
        reportedSel = 0;
        settle();
    }

    private void setConnection(InputConnection ic) throws Exception {
        for (String name : new String[]{"mStartedInputConnection", "mInputConnection"}) {
            try {
                Field f = InputMethodService.class.getDeclaredField(name);
                f.setAccessible(true);
                f.set(ime, ic);
            } catch (NoSuchFieldException ignored) {
                // not in this framework version
            }
        }
    }

    /** What Android does after the text changed: tell the keyboard where the cursor is now. */
    private void report() {
        int s = field.getSelectionStart(), e = field.getSelectionEnd();
        int cs = android.view.inputmethod.BaseInputConnection.getComposingSpanStart(field.getText());
        int ce = android.view.inputmethod.BaseInputConnection.getComposingSpanEnd(field.getText());
        ime.onUpdateSelection(reportedSel, reportedSel, s, e, cs, ce);
        reportedSel = e;
        settle();
    }

    /** Lets the background word lists finish and the main thread show their results. */
    private void settle() {
        Settle.now(ime);
    }

    private void type(String s, boolean reportEach) {
        for (int i = 0; i < s.length(); i++) {
            ime.onCharacterTyped(String.valueOf(s.charAt(i)));
            if (reportEach) report();
        }
    }

    private String text() {
        return field.getText().toString();
    }

    @SuppressWarnings("unchecked")
    private List<String> barWords() throws Exception {
        Field f = BlackBerryKeyboardView.class.getDeclaredField("suggestions");
        f.setAccessible(true);
        Field v = BlackBerryImeService.class.getDeclaredField("keyboardView");
        v.setAccessible(true);
        return (List<String>) f.get(v.get(ime));
    }

    private void copy(String s) {
        ((ClipboardManager) ime.getSystemService(Context.CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("", s));
        settle();
    }

    private void tap(int slot) {
        ime.onSwipeUpSuggestion(slot);
        report();
    }

    private void waitFor(long ms) {
        shadowOf(Looper.getMainLooper()).idleFor(Duration.ofMillis(ms));
        settle();
    }

    private void bar(String left, String middle, String right) throws Exception {
        assertEquals(Arrays.asList(left, middle, right), barWords());
    }

    @Test
    public void oneCopiedTextIsAsBefore() throws Exception {
        copy("first");
        bar("", "first", "");
        tap(0);
        tap(2);
        assertEquals("", text());
        tap(1);
        assertEquals("first", text());
    }

    @Test
    public void theNewestStaysInTheMiddle() throws Exception {
        copy("first");
        copy("second");
        bar("", "second", "first");
        copy("second");
        bar("", "second", "first");
        copy("first");
        bar("", "first", "second");
        copy("third");
        bar("", "third", "first");
    }

    @Test
    public void eachOneIsPastedByItself() throws Exception {
        copy("first");
        copy("second");
        tap(0);
        assertEquals("", text());
        tap(2);
        assertEquals("first", text());
        type(" ", true);
        bar("", "second", "");
        tap(1);
        assertEquals("first second", text());
        type(" ", true);
        assertEquals(false, barWords().contains("second"));
    }

    @Test
    public void theOtherOneTakesTheMiddleAfterTheNewest() throws Exception {
        copy("first");
        copy("second");
        tap(1);
        type(" ", true);
        bar("", "first", "");
        tap(1);
        assertEquals("second first", text());
    }

    @Test
    public void undoKeepsItsPlace() throws Exception {
        type("hello ", true);
        ime.onSwipeLeftDeleteWord();
        report();
        copy("first");
        waitFor(500);
        bar("Undo", "first", "");
        copy("second");
        bar("Undo", "second", "first");
        tap(0);
        assertEquals("hello", text().trim());
    }

    @Test
    public void undoDoesNotTakeTheTapOfACopiedText() throws Exception {
        type("hello ", true);
        ime.onSwipeLeftDeleteWord();
        report();
        copy("first");
        copy("second");
        waitFor(500);
        tap(2);
        assertEquals("first", text());
    }

    @Test
    public void arabicIsTheOtherWayRound() throws Exception {
        start(KeyboardPreferences.LANG_AR);
        copy("first");
        copy("second");
        bar("first", "second", "");
        type("سلام ", true);
        ime.onSwipeLeftDeleteWord();
        report();
        copy("third");
        waitFor(500);
        bar("second", "third", "تراجع");
        tap(0);
        assertEquals("second", text());
    }

    @Test
    public void eachOneLeavesAfterItsOwnMinute() throws Exception {
        copy("first");
        waitFor(40_000);
        copy("second");
        bar("", "second", "first");
        waitFor(21_000);
        bar("", "second", "");
        tap(2);
        assertEquals("", text());
        waitFor(40_000);
        assertEquals(false, barWords().contains("second"));
    }

    @Test
    public void theClipboardStaysOpenAfterPasting() throws Exception {
        copy("first");
        copy("second");
        ime.onToggleClipboardMenu();
        settle();
        View panel = panel();
        assertEquals(View.VISIBLE, panel.getVisibility());
        find(panel, "first").performClick();
        report();
        find(panel, "second").performClick();
        report();
        assertEquals("first second ", text());
        assertEquals(View.VISIBLE, panel.getVisibility());
    }

    private View panel() throws Exception {
        Field f = BlackBerryImeService.class.getDeclaredField("clipboardDrawerView");
        f.setAccessible(true);
        return (View) f.get(ime);
    }

    private static View find(View v, String text) {
        if (v instanceof TextView && text.contentEquals(((TextView) v).getText())) return v;
        if (v instanceof ViewGroup) {
            for (int i = 0; i < ((ViewGroup) v).getChildCount(); i++) {
                View found = find(((ViewGroup) v).getChildAt(i), text);
                if (found != null) return found;
            }
        }
        return null;
    }
}
