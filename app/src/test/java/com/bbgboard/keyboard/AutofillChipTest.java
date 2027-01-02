package com.bbgboard.keyboard;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.view.View;
import android.view.ViewGroup;

import androidx.autofill.inline.common.TextViewStyle;
import androidx.autofill.inline.common.ViewStyle;
import androidx.autofill.inline.v1.InlineSuggestionUi;

import java.lang.reflect.Method;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.GraphicsMode;

/** An autofill chip drawn by Android's own library: a long name must not push the icon aside. */
@RunWith(RobolectricTestRunner.class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = 34)
public class AutofillChipTest {
    private static final int WIDTH = 309, HEIGHT = 93;

    static ViewGroup chip(String title, int direction) throws Exception {
        Context c = RuntimeEnvironment.getApplication();
        PendingIntent none = PendingIntent.getActivity(c, 0, new Intent(), PendingIntent.FLAG_IMMUTABLE);
        InlineSuggestionUi.Content content = InlineSuggestionUi.newContentBuilder(none).setTitle(title).setSubtitle("remote login")
                .setStartIcon(Icon.createWithBitmap(Bitmap.createBitmap(72, 72, Bitmap.Config.ARGB_8888))).build();
        InlineSuggestionUi.Style.Builder style = InlineSuggestionUi.newStyleBuilder().setLayoutDirection(direction)
                .setTitleStyle(new TextViewStyle.Builder().setTextSize(14f).build())
                .setSubtitleStyle(new TextViewStyle.Builder().setTextSize(11f).build());
        BlackBerryImeService.setAutofillChipStyle(style, new ViewStyle.Builder().setBackgroundColor(0xFF313131),
                c.getResources().getDisplayMetrics().density);
        Method render = null;
        for (Method m : InlineSuggestionUi.class.getDeclaredMethods()) {
            if (m.getName().equals("render") && m.getParameterTypes().length == 3) render = m;
        }
        render.setAccessible(true);
        ViewGroup v = (ViewGroup) render.invoke(null, c, content, style.build());
        v.measure(View.MeasureSpec.makeMeasureSpec(WIDTH, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(HEIGHT, View.MeasureSpec.EXACTLY));
        v.layout(0, 0, WIDTH, HEIGHT);
        return v;
    }

    private static final String[] NAMES = {"DESKTOP-3F7K remote login", "kanjan.long.name", "محمد الغامدي عبدالله", "MY", "Al"};

    /** Whatever crosses the chip's padding is cut. */
    private static void iconIsWhole(int direction) throws Exception {
        for (String name : NAMES) {
            ViewGroup v = chip(name, direction);
            View icon = v.getChildAt(0);
            assertTrue(name + " " + icon.getLeft(), icon.getLeft() >= v.getPaddingLeft());
            assertTrue(name + " " + icon.getRight(), icon.getRight() <= WIDTH - v.getPaddingRight());
        }
    }

    @Test
    @Config(qualifiers = "en-rUS-w416dp-h843dp-port-480dpi")
    public void aLongNameKeepsTheIconWhole() throws Exception {
        iconIsWhole(View.LAYOUT_DIRECTION_LTR);
        iconIsWhole(View.LAYOUT_DIRECTION_RTL);
        assertEquals("the usual 12dp", 36, chip("MY", View.LAYOUT_DIRECTION_LTR).getChildAt(0).getLeft());
    }

    @Test
    @Config(qualifiers = "en-rUS-w411dp-h843dp-port-420dpi")
    public void alsoOnAnotherDensity() throws Exception {
        iconIsWhole(View.LAYOUT_DIRECTION_LTR);
        iconIsWhole(View.LAYOUT_DIRECTION_RTL);
    }
}
