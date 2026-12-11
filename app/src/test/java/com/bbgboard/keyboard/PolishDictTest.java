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

public class PolishDictTest {

    @Test
    public void polishListStaysWithinLimits() throws Exception {
        Set<String> pl = new HashSet<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                new FileInputStream("src/main/assets/dict_pl.txt"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) assertTrue(line, pl.add(line));
            }
        }
        assertTrue(pl.size() <= 20000);
        assertTrue(pl.contains("cześć"));
        assertTrue(pl.contains("dziękuję"));
        assertTrue(pl.contains("polska"));
        assertTrue(pl.contains("Polsce"));
        String lower = "aąbcćdeęfghijklłmnńoóprsśtuwyzźż";
        for (String w : pl) {
            assertTrue(w, w.length() <= 20);
            for (int i = 0; i < w.length(); i++) {
                char c = w.charAt(i);
                boolean ok = lower.indexOf(c) >= 0
                        || (i == 0 && lower.indexOf(Character.toLowerCase(c)) >= 0);
                assertTrue(w, ok);
            }
        }
        // The vulgar words of the safety rule are gone.
        assertFalse(pl.contains("kurwa"));
        assertFalse(pl.contains("chuj"));
        assertFalse(pl.contains("pierdolić"));
    }
}
