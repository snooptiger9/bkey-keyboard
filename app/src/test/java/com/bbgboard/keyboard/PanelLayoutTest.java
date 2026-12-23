package com.bbgboard.keyboard;

import static org.junit.Assert.assertTrue;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowLooper;

/**
 * Every window of the keyboard (the keys, tools, clipboard, emoji, GIF, stickers, text faces and
 * the fields that open over the keys) fits the screen: upright, held sideways, on a large screen
 * and beside a camera cutout, in English and Arabic. Nothing is cut at the screen's or a panel's
 * edge, nothing reaches into the side padding, and on its side the keyboard takes at most
 * half the screen.
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class PanelLayoutTest {

    @Test
    @Config(qualifiers = "w411dp-h891dp-port")
    public void phoneUpright() throws Exception { checkAll(false, 0); }

    @Test
    @Config(qualifiers = "w891dp-h411dp-land")
    public void phoneSideways() throws Exception { checkAll(false, 0); }

    @Test
    @Config(qualifiers = "w891dp-h411dp-land")
    public void phoneSidewaysArabicBesideCutout() throws Exception { checkAll(true, 35); }

    @Test
    @Config(qualifiers = "w673dp-h841dp-port")
    public void foldableUpright() throws Exception { checkAll(true, 0); }

    @Test
    @Config(qualifiers = "w900dp-h673dp-land")
    public void foldableSidewaysBesideCutout() throws Exception { checkAll(true, 35); }

    private BlackBerryImeService ime;
    private View frame;
    private final List<String> problems = new ArrayList<>();

    private void checkAll(boolean arabic, int cutoutDp) throws Exception {
        ime = Robolectric.buildService(BlackBerryImeService.class).create().get();
        new KeyboardPreferences(ime).setTranslateConsented(true);
        frame = ime.onCreateInputView();
        if (arabic) {
            Object kv = get("keyboardView");
            Method set = BlackBerryKeyboardView.class.getDeclaredMethod("setCurrentLanguage", String.class);
            set.setAccessible(true);
            set.invoke(kv, KeyboardPreferences.LANG_AR);
            ime.onLanguageChanged(true);
        }
        if (cutoutDp > 0) {
            View root = (View) get("rootContainer");
            int pad = Math.round(cutoutDp * root.getResources().getDisplayMetrics().density);
            root.setPadding(pad, root.getPaddingTop(), pad, root.getPaddingBottom());
        }
        settle();

        check("keys");
        View kv = (View) get("keyboardView");
        android.util.DisplayMetrics dm = kv.getResources().getDisplayMetrics();
        if (dm.widthPixels > dm.heightPixels && kv.getHeight() > dm.heightPixels / 2 + 1) {
            problems.add("keys: the keyboard takes " + kv.getHeight() + "px of a " + dm.heightPixels
                    + "px screen on its side (at most half)");
        }
        call("showToolsPanel");
        check("tools");
        call("showKeyboardMain");
        ime.onToggleClipboardMenu();
        check("clipboard");
        call("showKeyboardMain");
        ime.onToggleEmoji();
        check("emoji");
        call("openEmojiSearchKeyboard");
        check("emoji search");
        call("showKeyboardMain");
        ime.onToggleEmoji();
        call("showKaomojiPanel");
        check("text faces");
        call("showStickerPanel");
        check("stickers");
        if (BuildConfig.GIF_ENABLED) {
            Method section = BlackBerryImeService.class.getDeclaredMethod("setStickerSection", boolean.class);
            section.setAccessible(true);
            section.invoke(ime, false);
            check("my stickers");
            section.invoke(ime, true);
            set("klipyStickerSearchMode", true);
            call("applySearchBarMode");
            call("openGifSearchKeyboard");
            check("KLIPY sticker search");
            call("showKeyboardMain");
            ime.onToggleEmoji();
            call("showStickerPanel");
        }
        call("openStickerMaker");
        check("sticker maker");
        call("showKeyboardMain");
        if (BuildConfig.GIF_ENABLED) {
            ime.onToggleEmoji();
            call("showGifPanel");
            check("GIF");
            call("openGifSearchKeyboard");
            check("GIF search");
            call("showKeyboardMain");
        }
        if (BuildConfig.OTP_FEATURES_ENABLED) {
            call("toggleTranslate");
            check("translate");
            call("showKeyboardMain");
        }
        assertTrue(String.join("\n", problems), problems.isEmpty());
    }

    private void check(String panel) {
        settle();
        View root = (View) getQuiet("rootContainer");
        float rootLeft = offset(root)[0];
        float contentLeft = rootLeft + root.getPaddingLeft();
        float contentRight = rootLeft + root.getWidth() - root.getPaddingRight();
        walk(frame, new RectF(0, 0, frame.getWidth(), frame.getHeight()), false, false,
                panel, contentLeft, contentRight, root);
    }

    /** Looks at every view on screen: one partly hidden by its parent or the window is cut. */
    private void walk(View v, RectF clip, boolean inVScroll, boolean inHScroll, String panel,
                      float contentLeft, float contentRight, View root) {
        if (v.getVisibility() != View.VISIBLE || v.getWidth() <= 0 || v.getHeight() <= 0) return;
        float[] o = offset(v);
        RectF r = new RectF(o[0], o[1], o[0] + v.getWidth(), o[1] + v.getHeight());
        RectF seen = new RectF(r);
        if (!seen.intersect(clip)) return;   // off screen: another page, or scrolled away
        boolean insideRoot = isInside(v, root) && v != root;
        // Only what draws something counts: a plain row of buttons is judged by its buttons.
        // The tools pager's strip of pages is wider than the screen on purpose; its pages are judged.
        boolean draws = !(v instanceof ViewGroup) || v.getBackground() != null;
        boolean pagerStrip = v.getParent() != null && v.getParent().getClass().getSimpleName().equals("ToolsPager");
        if (insideRoot && draws && !pagerStrip && v.getAlpha() > 0f) {
            float slack = 1.5f;
            boolean cutX = !inHScroll && (seen.left > r.left + slack || seen.right < r.right - slack);
            boolean cutY = !inVScroll && (seen.top > r.top + slack || seen.bottom < r.bottom - slack);
            boolean inPadding = !inHScroll && (r.left < contentLeft - slack || r.right > contentRight + slack);
            if (cutX || cutY || inPadding) {
                problems.add(String.format("%s: %s at %s, shown %s%s", panel, name(v), r.toShortString(),
                        seen.toShortString(), inPadding ? " (in the side padding)" : ""));
                return;   // its children would only repeat it
            }
        }
        if (!(v instanceof ViewGroup)) return;
        ViewGroup g = (ViewGroup) v;
        RectF childClip = new RectF(clip);
        if (g.getClipChildren() && g != root && !childClip.intersect(r)) return;
        boolean vs = inVScroll || v instanceof ScrollView || v.canScrollVertically(1) || v.canScrollVertically(-1);
        // A scrolling row may show part of its next item; the tools pager turns whole pages, so
        // its pages must line up with the screen and are judged like everything else.
        boolean pager = v.getClass().getSimpleName().equals("ToolsPager");
        boolean hs = inHScroll || (!pager && (v instanceof HorizontalScrollView
                || v.canScrollHorizontally(1) || v.canScrollHorizontally(-1)));
        for (int i = 0; i < g.getChildCount(); i++) {
            walk(g.getChildAt(i), childClip, vs, hs, panel, contentLeft, contentRight, root);
        }
    }

    private static boolean isInside(View v, View root) {
        for (View c = v; c != null; c = c.getParent() instanceof View ? (View) c.getParent() : null) {
            if (c == root) return true;
        }
        return false;
    }

    private float[] offset(View v) {
        float x = 0, y = 0;
        for (View c = v; c != null && c != frame; ) {
            x += c.getLeft();
            y += c.getTop();
            if (!(c.getParent() instanceof View)) break;
            View p = (View) c.getParent();
            x -= p.getScrollX();
            y -= p.getScrollY();
            c = p;
        }
        return new float[]{x, y};
    }

    private static String name(View v) {
        CharSequence d = v.getContentDescription();
        String text = v instanceof android.widget.TextView ? String.valueOf(((android.widget.TextView) v).getText()) : null;
        return v.getClass().getSimpleName() + (d != null ? " \"" + d + "\"" : text != null && !text.isEmpty() ? " \"" + text + "\"" : "");
    }

    private void settle() {
        android.util.DisplayMetrics dm = frame.getResources().getDisplayMetrics();
        for (int i = 0; i < 3; i++) {
            ShadowLooper.idleMainLooper(2, java.util.concurrent.TimeUnit.SECONDS);
            frame.measure(View.MeasureSpec.makeMeasureSpec(dm.widthPixels, View.MeasureSpec.EXACTLY),
                    View.MeasureSpec.makeMeasureSpec(dm.heightPixels, View.MeasureSpec.AT_MOST));
            frame.layout(0, 0, dm.widthPixels, frame.getMeasuredHeight());
        }
    }

    private Object get(String field) throws Exception {
        Field f = BlackBerryImeService.class.getDeclaredField(field);
        f.setAccessible(true);
        return f.get(ime);
    }

    private Object getQuiet(String field) {
        try { return get(field); } catch (Exception e) { throw new RuntimeException(e); }
    }

    private void set(String field, Object value) throws Exception {
        Field f = BlackBerryImeService.class.getDeclaredField(field);
        f.setAccessible(true);
        f.set(ime, value);
    }

    private void call(String method) throws Exception {
        Method m = BlackBerryImeService.class.getDeclaredMethod(method);
        m.setAccessible(true);
        m.invoke(ime);
    }
}
