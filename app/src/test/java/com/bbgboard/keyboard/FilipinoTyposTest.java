package com.bbgboard.keyboard;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

public class FilipinoTyposTest {

    private static Set<String> dictionary(String lang) throws Exception {
        Set<String> words = new HashSet<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                new FileInputStream("src/main/assets/dict_" + lang + ".txt"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) words.add(line.toLowerCase());
            }
        }
        return words;
    }

    @Test
    public void fixesKnownMisspellings() {
        assertEquals("kailan", FilipinoTypos.get("kaylan"));
        assertEquals(null, FilipinoTypos.get("lng"));
    }

    @Test
    public void misspellingsAreNotWordsAndFixesAre() throws Exception {
        Set<String> dict = dictionary("fil");
        for (Map.Entry<String, String> e : FilipinoTypos.all().entrySet()) {
            assertEquals(PredictionEngine.fold(e.getKey()), e.getKey());
            assertTrue(e.getKey(), e.getKey().length() >= 3);
            assertFalse(e.getKey() + " is in the word list", dict.contains(e.getKey()));
            for (String part : e.getValue().split(" ")) {
                assertTrue(e.getValue() + " is not in the word list", dict.contains(part.toLowerCase()));
            }
        }
    }
}
