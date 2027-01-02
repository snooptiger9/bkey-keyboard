package com.bbgboard.keyboard;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

public class DutchTyposTest {

    private static Set<String> lines(File f) throws Exception {
        Set<String> words = new HashSet<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                new FileInputStream(f), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) words.add(line.split("\\s+")[0]);
            }
        }
        return words;
    }

    private static Set<String> dictionary(String lang) throws Exception {
        return lines(new File("src/main/assets/dict_" + lang + ".txt"));
    }

    @Test
    public void fixesKnownMisspellings() {
        assertEquals("op zich", DutchTypos.get("opzich"));
        assertEquals("nog steeds", DutchTypos.get("nogsteeds"));
        assertEquals("interessant", DutchTypos.get("interresant"));
        assertEquals("misschien", DutchTypos.get("mischien"));
        assertEquals("geprobeerd", DutchTypos.get("geprobeert"));
        assertEquals("ideeën", DutchTypos.get("ideeen"));
        assertEquals("geïnteresseerd", DutchTypos.get("geinteresseerd"));
        assertEquals("België", DutchTypos.get("belgie"));
        assertNull(DutchTypos.get("ideeën"));
        // Real words are never changed, even when they look like a word without its accents.
        assertNull(DutchTypos.get("een"));
        assertNull(DutchTypos.get("heel"));
        assertNull(DutchTypos.get("geen"));
        assertNull(DutchTypos.get("alsjeblief"));
    }

    @Test
    public void keysAreFoldedLongEnoughAndChangeTheWord() {
        for (Map.Entry<String, String> e : DutchTypos.all().entrySet()) {
            assertEquals(PredictionEngine.fold(e.getKey()), e.getKey());
            assertTrue(e.getKey(), e.getKey().length() >= 3);
            assertFalse(e.getKey().equals(e.getValue()));
        }
    }

    @Test
    public void misspellingsAreNotWordsInAnyLanguageAndFixesAreDutch() throws Exception {
        Set<String> nl = dictionary("nl");
        Set<String> all = new HashSet<>();
        File[] dicts = new File("src/main/assets").listFiles((d, n) -> n.startsWith("dict_"));
        for (File f : dicts) for (String w : lines(f)) all.add(w.toLowerCase());
        for (Map.Entry<String, String> e : DutchTypos.all().entrySet()) {
            // "Belgie" is the Czech name of Belgium.
            if (!"belgie".equals(e.getKey())) assertFalse(e.getKey() + " is a word in a dictionary", all.contains(e.getKey()));
            for (String part : e.getValue().split(" ")) {
                assertTrue(part + " is not in the Dutch list", nl.contains(part) || nl.contains(
                        Character.toUpperCase(part.charAt(0)) + part.substring(1)));
            }
        }
    }

    @Test
    public void dutchAccentsAreStrippedForTheBareIndex() {
        assertEquals("ideeen", PredictionEngine.stripLatinAccents("ideeën"));
        assertEquals("geinteresseerd", PredictionEngine.stripLatinAccents("geïnteresseerd"));
        assertEquals("een", PredictionEngine.stripLatinAccents("één"));
        assertEquals("reunie", PredictionEngine.stripLatinAccents("reünie"));
    }
}
