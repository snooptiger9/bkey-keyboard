package com.bbgboard.keyboard;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class EmojiListTest {

    private static List<String> all() throws Exception {
        Field f = BlackBerryImeService.class.getDeclaredField("EMOJI_CATEGORIES");
        f.setAccessible(true);
        List<String> out = new ArrayList<>();
        for (String[] category : (String[][]) f.get(null)) for (String em : category) out.add(em);
        return out;
    }

    @Test
    public void noEmojiIsListedTwice() throws Exception {
        Set<String> seen = new HashSet<>();
        for (String em : all()) assertTrue(em, seen.add(em));
    }

    @Test
    public void everyEmojiCanBeSearched() throws Exception {
        Set<String> words = new HashSet<>();
        for (String line : Files.readAllLines(Paths.get("src/main/assets/emoji_kw/en.txt"), StandardCharsets.UTF_8)) {
            words.add(line.split("\t")[0]);
        }
        for (String em : all()) assertTrue(em, words.contains(em));
    }

    @Test
    public void womanAndManVersions() throws Exception {
        assertEquals("👩‍⚕️", BlackBerryImeService.genderVersion("🧑‍⚕️", true));
        assertEquals("👨‍🦰", BlackBerryImeService.genderVersion("🧑‍🦰", false));
        assertEquals("👮‍♀️", BlackBerryImeService.genderVersion("👮", true));
        assertEquals("🕵️‍♂️", BlackBerryImeService.genderVersion("🕵️", false));
        for (String em : new String[]{"🧑", "🧑‍🎄", "🧑‍🤝‍🧑", "👨‍👩‍👧‍👦", "👍", "😀", "🧕", "👸", "🧑‍🦼", "🏃", "🚴", "🧘"}) {
            assertNull(em, BlackBerryImeService.genderVersion(em, true));
        }
        int with = 0;
        for (String em : all()) if (BlackBerryImeService.genderVersion(em, true) != null) with++;
        assertEquals(52, with);
    }
}
