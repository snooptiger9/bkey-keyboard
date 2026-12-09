package com.bbgboard.keyboard;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

public class ItalianTyposTest {

    private static Set<String> dictionary(String lang) throws Exception {
        Set<String> words = new HashSet<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                new FileInputStream("src/main/assets/dict_" + lang + ".txt"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) words.add(line.split("\\s+")[0]);
            }
        }
        return words;
    }

    @Test
    public void fixesKnownMisspellings() {
        assertEquals("perché", ItalianTypos.get("perchè"));
        assertEquals("più", ItalianTypos.get("piu"));
        assertEquals("proprio", ItalianTypos.get("propio"));
        assertNull(ItalianTypos.get("perché"));
        // Real words and accepted spellings are never changed.
        assertNull(ItalianTypos.get("cosi"));
        assertNull(ItalianTypos.get("pero"));
        assertNull(ItalianTypos.get("sopratutto"));
    }

    @Test
    public void keysAreFoldedLongEnoughAndChangeTheWord() {
        for (Map.Entry<String, String> e : ItalianTypos.all().entrySet()) {
            assertEquals(PredictionEngine.fold(e.getKey()), e.getKey());
            assertTrue(e.getKey(), e.getKey().length() >= 3);
            assertFalse(e.getKey().equals(e.getValue()));
        }
    }

    @Test
    public void misspellingsAreNotItalianWords() throws Exception {
        Set<String> it = dictionary("it");
        for (String typo : ItalianTypos.all().keySet()) {
            assertFalse(typo + " is in the Italian list", it.contains(typo));
        }
    }

    @Test
    public void italianListStaysWithinLimits() throws Exception {
        Set<String> it = dictionary("it");
        assertTrue(it.size() <= 25000);
        assertTrue(it.contains("ciao"));
        assertTrue(it.contains("perché"));
        assertTrue(it.contains("Italia"));
        for (String w : it) {
            for (int i = 0; i < w.length(); i++) {
                assertTrue(w, Character.isLetter(w.charAt(i)));
            }
        }
        // The vulgar words of the safety rule are gone.
        assertFalse(it.contains("cazzo"));
        assertFalse(it.contains("vaffanculo"));
    }

    @Test
    public void accentsAreStrippedForTheBareIndex() {
        assertEquals("citta", PredictionEngine.stripLatinAccents("città"));
        assertEquals("perche", PredictionEngine.stripLatinAccents("perché"));
    }
}
