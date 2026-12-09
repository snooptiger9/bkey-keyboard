package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * Certain Malay misspellings (never right on their own), each with its standard spelling (DBP):
 * di/ke written apart from the word after them (dimana → di mana, kesini → ke sini), a missing
 * double g (mengunakan → menggunakan), samada → sama ada. Every pair was checked twice. First
 * automatically: the misspelling is rejected by the MyEja Malay Hunspell dictionary, is not a word
 * in any of the keyboard's dictionaries and is seen in Malay subtitles; the correction is accepted
 * by Hunspell. Then by reading each pair again. Other words stay suggestions only.
 */
final class MalayTypos {
    private MalayTypos() {}

    private static final Map<String, String> MAP = new HashMap<>();
    static {
        String[] p = {
            "mengunakan", "menggunakan", "mengambarkan", "menggambarkan", "menganggu", "mengganggu", "dimana", "di mana",
            "disini", "di sini", "disana", "di sana", "kesana", "ke sana", "kesini", "ke sini",
            "kemana", "ke mana", "diatas", "di atas", "dibawah", "di bawah", "didalam", "di dalam",
            "diluar", "di luar", "dirumah", "di rumah", "kerumah", "ke rumah", "terimakasih", "terima kasih",
            "pengunaan", "penggunaan", "mengangap", "menganggap", "tangungjawab", "tanggungjawab", "bertangungjawab", "bertanggungjawab",
            "samada", "sama ada", "walaubagaimanapun", "walau bagaimanapun", "dibelakang", "di belakang", "didepan", "di depan",
            "disebelah", "di sebelah", "diantara", "di antara", "kedalam", "ke dalam", "diatasnya", "di atasnya",
            "disitu", "di situ", "kesitu", "ke situ", "mengunakannya", "menggunakannya", "menganggunya", "mengganggunya",
            "tergangu", "terganggu", "tingal", "tinggal", "mengigit", "menggigit", "mengoreng", "menggoreng",
            "mengali", "menggali", "mengantikan", "menggantikan", "mengalakkan", "menggalakkan", "mengoda", "menggoda",
            "mengerakkan", "menggerakkan", "keatas", "ke atas", "kebawah", "ke bawah", "kehadapan", "ke hadapan",
            "dihadapan", "di hadapan", "disamping", "di samping"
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
