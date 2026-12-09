package com.bbgboard.keyboard;

import java.util.HashMap;
import java.util.Map;

/**
 * Certain Italian misspellings (never right on their own), each with its standard spelling:
 * perchè → perché, piu → più, quì → qui, propio → proprio... Every pair
 * was checked twice. First automatically: the misspelling is rejected by the Italian Hunspell
 * dictionary and is not a word in dict_it.txt; the correction is accepted by Hunspell. Then by
 * reading each pair again: real words and accepted variants (cosi, pero, dò, sopratutto) were
 * left out, and so were two-letter ones (pò, fà), since words that short are never
 * corrected, and slips that are real words in another of the keyboard's languages (fara,
 * verra, dira). Words that are never right without their final accent (future tense "andra",
 * weekdays "lunedi", "citta", "caffe") are fixed; every other word typed without its accent only
 * shows the accented word as a suggestion.
 */
final class ItalianTypos {
    private ItalianTypos() {}

    private static final Map<String, String> MAP = new HashMap<>();
    static {
        String[] p = {
            "perche", "perché", "perchè", "perché", "poichè", "poiché", "affinchè", "affinché",
            "benchè", "benché", "finchè", "finché", "sicchè", "sicché", "cosicchè", "cosicché",
            "piu", "più", "puo", "può", "gia", "già",
            "cioe", "cioè", "propio", "proprio", "daccordo", "d'accordo",
            "efficente", "efficiente", "sufficente", "sufficiente", "deficente", "deficiente", "coscenza", "coscienza",
            "conoscienza", "conoscenza", "aereoporto", "aeroporto", "areoporto", "aeroporto", "aereoplano", "aeroplano",
            "eccezzione", "eccezione", "purtoppo", "purtroppo", "pultroppo", "purtroppo", "inanzitutto", "innanzitutto",
            "stò", "sto", "quì", "qui",
            "quà", "qua", "blù", "blu", "grazzie", "grazie",
            "accellerare", "accelerare", "ingegniere", "ingegnere", "entusiamo", "entusiasmo", "propietario", "proprietario",
            "cosidetto", "cosiddetto",
            "prendera", "prenderà", "moriro", "morirò", "perdero", "perderò", "scrivero", "scriverò",
            "chiedera", "chiederà", "smettero", "smetterò", "dovra", "dovrà", "andra", "andrà",
            "avra", "avrà", "sapra", "saprà", "dovro", "dovrò", "andro", "andrò",
            "lunedi", "lunedì", "martedi", "martedì", "mercoledi", "mercoledì", "giovedi", "giovedì",
            "venerdi", "venerdì", "citta", "città", "virtu", "virtù", "universita", "università",
            "societa", "società", "verita", "verità", "possibilita", "possibilità", "realta", "realtà",
            "caffe", "caffè", "caffé", "caffè", "gioventu", "gioventù", "lassu", "lassù",
            "laggiu", "laggiù", "quaggiu", "quaggiù", "piú", "più", "attivita", "attività",
            "qualita", "qualità", "novita", "novità", "volonta", "volontà", "difficolta", "difficoltà",
            "comunita", "comunità"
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
