package com.bbgboard.keyboard;

import static org.junit.Assert.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

/** Well-known countries and capitals are in the lists the suggestions come from. */
public class PlaceNamesTest {

    private static void has(String lang, String... names) throws Exception {
        Set<String> words = new HashSet<>(Files.readAllLines(
                Paths.get("src/main/assets/dict_" + lang + ".txt"), StandardCharsets.UTF_8));
        for (String n : names) assertTrue(lang + " " + n, words.contains(n));
    }

    @Test
    public void countriesAndCapitals() throws Exception {
        has("ar", "الدوحة", "المنامة", "عمان", "صنعاء", "الإمارات", "السعودي", "الإماراتي", "الكويتي");
        has("ru", "Россия", "Украина", "Париж", "Лондон", "Берлин");
        has("tr", "Londra", "Irak");
        has("pt", "Brasil", "Portugal");
        has("pt_br", "Brasil", "Portugal");
        has("it", "Berlino", "Turchia");
        has("ro", "Germania", "Londra");
        has("id", "Jepang", "Malaysia");
        has("fil", "Japan", "Singapore");
    }
}
