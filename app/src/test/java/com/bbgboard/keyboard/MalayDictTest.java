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

public class MalayDictTest {

    @Test
    public void malayListStaysWithinLimits() throws Exception {
        Set<String> ms = new HashSet<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(
                new FileInputStream("src/main/assets/dict_ms.txt"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) assertTrue(line, ms.add(line));
            }
        }
        assertTrue(ms.size() <= 20000);
        assertTrue(ms.contains("saya"));
        assertTrue(ms.contains("terima"));
        assertTrue(ms.contains("Malaysia"));
        for (String w : ms) {
            for (int i = 0; i < w.length(); i++) {
                char c = w.charAt(i);
                assertTrue(w, (c >= 'a' && c <= 'z') || (i == 0 && c >= 'A' && c <= 'Z'));
            }
        }
        // The vulgar words of the safety rule are gone.
        assertFalse(ms.contains("pukimak"));
        assertFalse(ms.contains("bangsat"));
    }
}
