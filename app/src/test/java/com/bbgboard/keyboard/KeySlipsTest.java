package com.bbgboard.keyboard;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

public class KeySlipsTest {

    private static Set<String> lines(File f, boolean lower) throws Exception {
        Set<String> out = new HashSet<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) out.add(lower ? line.toLowerCase() : line);
            }
        }
        return out;
    }

    @Test
    public void slipsAreNeverWordsAndFixesAre() throws Exception {
        File assets = new File("src/main/assets");
        Set<String> all = new HashSet<>();
        File[] dicts = assets.listFiles((d, n) -> n.startsWith("dict_"));
        for (File f : dicts) all.addAll(lines(f, true));
        File[] slips = assets.listFiles((d, n) -> n.startsWith("keytypos_"));
        assertTrue(slips.length > 0);
        for (File f : slips) {
            String lang = f.getName().substring("keytypos_".length(), f.getName().length() - 4);
            Set<String> own = lines(new File(assets, "dict_" + lang + ".txt"), true);
            Set<String> seen = new HashSet<>();
            for (String line : lines(f, false)) {
                String[] p = line.split("\t");
                assertEquals(line, 2, p.length);
                assertTrue(line, p[0].length() >= 5);
                assertTrue(line, seen.add(p[0]));
                assertFalse(p[0] + " is a word", all.contains(p[0].toLowerCase()));
                assertTrue(p[1] + " is not a " + lang + " word", own.contains(p[1]));
                assertEquals(line, p[0].length(), p[1].length());
            }
        }
    }
}
