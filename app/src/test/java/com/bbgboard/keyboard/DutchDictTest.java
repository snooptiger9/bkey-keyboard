package com.bbgboard.keyboard;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

public class DutchDictTest {

    @Test
    public void dutchListStaysWithinLimits() throws Exception {
        Set<String> nl = new HashSet<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                new FileInputStream("src/main/assets/dict_nl.txt"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) assertTrue(line, nl.add(line));
            }
        }
        assertTrue(nl.size() <= 20000);
        assertTrue(nl.contains("dank"));
        assertTrue(nl.contains("alsjeblieft"));
        assertTrue(nl.contains("één"));
        assertTrue(nl.contains("ideeën"));
        assertTrue(nl.contains("geïnteresseerd"));
        assertTrue(nl.contains("Nederland"));
        assertTrue(nl.contains("België"));
        String lower = "abcdefghijklmnopqrstuvwxyzéèëïü";
        for (String w : nl) {
            assertTrue(w, w.length() <= 20);
            for (int i = 0; i < w.length(); i++) {
                char c = w.charAt(i);
                boolean ok = lower.indexOf(c) >= 0
                        || (i == 0 && lower.indexOf(Character.toLowerCase(c)) >= 0)
                        || w.startsWith("IJ") && i == 1;
                assertTrue(w, ok);
            }
        }
        // The vulgar words of the safety rule are gone.
        assertFalse(nl.contains("kut"));
        assertFalse(nl.contains("klootzak"));
        assertFalse(nl.contains("godverdomme"));
    }
}
