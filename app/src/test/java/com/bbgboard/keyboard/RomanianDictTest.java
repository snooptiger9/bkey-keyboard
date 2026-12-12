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

public class RomanianDictTest {

    @Test
    public void romanianListStaysWithinLimits() throws Exception {
        Set<String> ro = new HashSet<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                new FileInputStream("src/main/assets/dict_ro.txt"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) assertTrue(line, ro.add(line));
            }
        }
        assertTrue(ro.size() <= 20000);
        for (String w : new String[]{"și", "să", "în", "mulțumesc", "știu", "așa", "până", "copiii", "a", "o", "România"}) {
            assertTrue(w, ro.contains(w));
        }
        String lower = "abcdefghijklmnopqrstuvwxyzăâîșț";
        for (String w : ro) {
            for (int i = 0; i < w.length(); i++) {
                char c = w.charAt(i);
                boolean ok = lower.indexOf(c) >= 0 || (i == 0 && lower.indexOf(Character.toLowerCase(c)) >= 0);
                assertTrue(w, ok);
            }
            // Only the standard comma letters, never the old cedilla ones.
            assertFalse(w, w.indexOf('ş') >= 0 || w.indexOf('ţ') >= 0);
        }
        // Words typed without their diacritics are not in the list.
        for (String w : new String[]{"asa", "stiu", "multumesc", "intre", "sase"}) assertFalse(w, ro.contains(w));
        // Real words without diacritics stay.
        for (String w : new String[]{"sa", "ca", "fata", "casa", "mai", "peste", "tine", "sau"}) assertTrue(w, ro.contains(w));
        // The vulgar words of the safety rule are gone.
        for (String w : new String[]{"muie", "curvă", "căcat", "sex"}) assertFalse(w, ro.contains(w));
    }
}
