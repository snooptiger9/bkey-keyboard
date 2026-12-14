package com.bbgboard.keyboard;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.robolectric.Shadows.shadowOf;

import android.content.Context;
import android.inputmethodservice.InputMethodService;
import android.os.Looper;
import android.text.InputType;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

import org.robolectric.RuntimeEnvironment;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

/**
 * The real keyboard service typing into a real Android text field. The app's cursor reports
 * (onUpdateSelection) are sent the way Android sends them: after the text changed, and in the
 * fast-typing tests only after several letters.
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class TypingFlowTest {

    private BlackBerryImeService ime;
    private EditText field;
    private int reportedSel;

    @Before
    public void setUp() throws Exception {
        Context ctx = RuntimeEnvironment.getApplication();
        KeyboardPreferences prefs = new KeyboardPreferences(ctx);
        prefs.setEnabledLanguages(Arrays.asList(KeyboardPreferences.LANG_EN));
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
        for (int i = 0; i < 40; i++) {
            shadowOf(Looper.getMainLooper()).idle();
            try { Thread.sleep(15); } catch (InterruptedException ignored) { }
        }
        shadowOf(Looper.getMainLooper()).idle();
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

    @Test
    public void typingLetterByLetter() {
        type("hello world", true);
        assertEquals("hello world", text());
    }

    @Test
    public void fastTypingWithLateCursorReports() {
        type("good", false);   // four letters before the app reports anything
        report();
        type(" morning", false);
        report();
        assertEquals("good morning", text());
    }

    @Test
    public void spaceCorrectsATypo() {
        type("agian", true);
        type(" ", true);
        assertEquals("again ", text());
    }

    @Test
    public void spaceCorrectsATypoWhileTheAppIsBehind() {
        type("agian", false);
        type(" ", false);
        report();
        assertEquals("again ", text());
    }

    @Test
    public void pickTypesTheWordOnShow() throws Exception {
        type("hel", true);
        List<String> shown = barWords();
        String middle = shown.get(1);
        assertFalse("no word on show", middle.isEmpty());
        ime.onSwipeUpSuggestion(1);
        report();
        assertEquals(middle + " ", text());
    }

    @Test
    public void pickInAnOtherwiseEmptyFieldKeepsTheWord() throws Exception {
        // The Gemini case: the typed letters are the whole field; the pick must not empty it.
        type("wor", true);
        String middle = barWords().get(1);
        ime.onSwipeUpSuggestion(1);
        report();
        assertEquals(middle + " ", text());
    }

    @Test
    public void pickWithTheCursorInsideTheWord() throws Exception {
        type("helo", true);
        field.setSelection(2);   // he|lo
        report();
        String middle = barWords().get(1);
        assertFalse(middle.isEmpty());
        ime.onSwipeUpSuggestion(1);
        report();
        assertEquals(middle + " ", text());
    }

    @Test
    public void backspaceThenTypeAgain() {
        type("cat", true);
        ime.onBackspaceSingle();
        report();
        type("r", true);
        assertEquals("car", text());
    }

    @Test
    public void newFieldStartsClean() throws Exception {
        type("hello there", true);
        openField();
        type("hi", true);
        assertEquals("hi", text());
        assertTrue(barWords().stream().noneMatch(w -> w.equals("there")));
    }

    private void useLanguage(String code) throws Exception {
        Context ctx = RuntimeEnvironment.getApplication();
        new KeyboardPreferences(ctx).setEnabledLanguages(Arrays.asList(code));
        ime = Robolectric.buildService(BlackBerryImeService.class).create().get();
        ime.onCreateInputView();
        openField();
    }

    @Test
    public void arabicPickInAnEmptyFieldKeepsTheWord() throws Exception {
        // The exact case from the Gemini video: محم alone in the field, then a pick.
        useLanguage(KeyboardPreferences.LANG_AR);
        type("محم", true);
        String middle = barWords().get(1);
        assertFalse("no word on show", middle.isEmpty());
        ime.onSwipeUpSuggestion(1);
        report();
        assertEquals(middle + " ", text());
    }

    @Test
    public void flickTypesTheWordShownOnTheKey() throws Exception {
        Context ctx = RuntimeEnvironment.getApplication();
        ctx.getSharedPreferences("bb_keyboard_settings_v7", Context.MODE_PRIVATE).edit()
                .putBoolean("words_on_keys", true).commit();
        useLanguage(KeyboardPreferences.LANG_EN);
        type("hel", true);
        Field v = BlackBerryImeService.class.getDeclaredField("shownWords");
        v.setAccessible(true);
        @SuppressWarnings("unchecked")
        List<String> shown = (List<String>) v.get(ime);
        assertFalse("no words on show", shown.isEmpty() || shown.get(0).isEmpty());
        ime.onKeyWordFlick(0);
        report();
        assertEquals(shown.get(0) + " ", text());
    }
}
