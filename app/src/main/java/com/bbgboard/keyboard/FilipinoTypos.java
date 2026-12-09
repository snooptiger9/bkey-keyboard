package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * Certain Filipino misspellings (never right on their own). The list is short on purpose: Filipino
 * is often written in short or informal forms on purpose (lng, nmn, pano), and those are never
 * changed. Each pair was checked twice: the misspelling is not in the Tagalog word list or in any
 * of the keyboard's dictionaries, and the correction is in dict_fil.txt.
 */
final class FilipinoTypos {
    private FilipinoTypos() {}

    private static final Map<String, String> MAP = new HashMap<>();
    static {
        String[] p = {
            "kaylan", "kailan", "ngayun", "ngayon", "tayu", "tayo", "talga", "talaga"
        };
        for (int i = 0; i + 1 < p.length; i += 2) MAP.put(p[i], p[i + 1]);
    }

    /** The standard spelling for a certain misspelling, or null. */
    static String get(String word) {
        return MAP.get(word);
    }

    static Map<String, String> all() {
        return MAP;
    }
}
