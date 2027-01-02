package com.bbgboard.keyboard;

import static org.junit.Assert.assertEquals;
import static org.robolectric.Shadows.shadowOf;

import android.os.Looper;

import java.lang.reflect.Field;
import java.time.Duration;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

/** The open keyboard fades to a new theme, but not to a new size: a slider changes it many times. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class LookFadeTest {

    @Test
    public void onlyAPickedLookFades() throws Exception {
        BlackBerryImeService ime = Robolectric.buildService(BlackBerryImeService.class).create().get();
        ime.onCreateInputView();
        Field f = BlackBerryImeService.class.getDeclaredField("keyboardView");
        f.setAccessible(true);
        BlackBerryKeyboardView keys = (BlackBerryKeyboardView) f.get(ime);
        KeyboardPreferences prefs = new KeyboardPreferences(RuntimeEnvironment.getApplication());

        for (int dp = 1; dp < 20; dp++) {
            prefs.setBottomSpaceDp(dp);
            assertEquals(1f, keys.getAlpha(), 0f);
        }
        prefs.setKeyboardScale("", 1.2f);
        prefs.setSuggestionBarScale(1.1f);
        prefs.setKeyFontScale(1.1f);
        prefs.setSuggestionTextLevel(2);
        assertEquals(1f, keys.getAlpha(), 0f);

        prefs.setThemeMode(KeyboardPreferences.THEME_CREAM);
        assertEquals(0.55f, keys.getAlpha(), 0.01f);
        shadowOf(Looper.getMainLooper()).idleFor(Duration.ofMillis(400));
        assertEquals(1f, keys.getAlpha(), 0f);
    }
}
