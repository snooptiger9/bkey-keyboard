package com.bbgboard.keyboard;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Offline emoji search over the keyword lists in assets/emoji_kw (one file per typing language,
 * taken from Unicode CLDR emoji annotations). Each line is "emoji TAB name|keyword|keyword...".
 * Matching ignores case, accents, Arabic hamza forms, taa marbuta and a leading "ال".
 */
final class EmojiSearch {
    private EmojiSearch() {}

    static final class Index {
        final String[] emoji;
        /** Folded keywords per emoji; index 0 is the emoji's name. */
        final String[][] keys;
        /** Folded single words of all keywords per emoji, for word-prefix matching. */
        final String[][] words;

        Index(String[] emoji, String[][] keys, String[][] words) {
            this.emoji = emoji;
            this.keys = keys;
            this.words = words;
        }
    }

    static Index parse(InputStream in) throws IOException {
        List<String> em = new ArrayList<>();
        List<String[]> ks = new ArrayList<>();
        List<String[]> ws = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                int tab = line.indexOf('\t');
                if (tab <= 0) continue;
                String[] raw = line.substring(tab + 1).split("\\|");
                List<String> keys = new ArrayList<>();
                List<String> words = new ArrayList<>();
                for (String k : raw) {
                    String f = EmojiSuggester.fold(k);
                    if (f.isEmpty() || keys.contains(f)) continue;
                    keys.add(f);
                    for (String w : f.split("[\\s\\-:,.()]+")) {
                        w = word(w);
                        if (!w.isEmpty() && !words.contains(w)) words.add(w);
                    }
                }
                if (keys.isEmpty()) continue;
                em.add(line.substring(0, tab));
                ks.add(keys.toArray(new String[0]));
                ws.add(words.toArray(new String[0]));
            }
        }
        return new Index(em.toArray(new String[0]), ks.toArray(new String[0][]), ws.toArray(new String[0][]));
    }

    /** One folded word, without the Arabic article so "القلب" also matches "قلب". */
    private static String word(String w) {
        if (w.length() >= 4 && w.startsWith("ال")) return w.substring(2);
        return w;
    }

    /** Strips skin tones and variation selectors so a toned recent emoji matches its base. */
    static String base(String em) {
        StringBuilder sb = new StringBuilder(em.length());
        int i = 0;
        while (i < em.length()) {
            int cp = em.codePointAt(i);
            i += Character.charCount(cp);
            if (cp == 0xFE0F || (cp >= 0x1F3FB && cp <= 0x1F3FF)) continue;
            sb.appendCodePoint(cp);
        }
        return sb.toString();
    }

    private static int keyScore(String[] keys, String[] words, String q, String[] tokens) {
        int best = 0;
        for (int i = 0; i < keys.length; i++) {
            String k = keys[i];
            int s = 0;
            if (k.equals(q)) s = i == 0 ? 105 : 100;
            else if (k.startsWith(q)) s = 70 - Math.min(20, k.length() - q.length());
            else if (q.length() >= 3 && k.contains(q)) s = 20;
            if (s > best) best = s;
        }
        // Word by word: every typed word must start one of the emoji's words.
        int sum = 0;
        for (String t : tokens) {
            String tw = word(t);
            int tb = 0;
            for (String w : words) {
                if (w.equals(tw)) { tb = 55; break; }
                if (w.startsWith(tw) && tb < 45) tb = 45;
            }
            if (tb == 0) { sum = -1; break; }
            sum += tb;
        }
        if (sum > 0) {
            int s = tokens.length == 1 ? sum : 35 + sum / tokens.length;
            if (s > best) best = s;
        }
        // An emoji whose own name starts with the query ("قلب أحمر" for "قلب") is the likelier pick.
        if (best > 0 && keys.length > 0 && keys[0].startsWith(q)) best += 15;
        return best;
    }

    /**
     * Emoji matching the query, best first. Exact keyword matches come before prefixes, and
     * recently used emoji are lifted. {@code extra} (may be null) is an emoji the keyboard's own
     * word list ties to the query; it goes first.
     */
    static List<String> search(List<Index> indexes, String query, String extra, List<String> recents, int limit) {
        String q = EmojiSuggester.fold(query == null ? "" : query);
        if (q.isEmpty()) return Collections.emptyList();
        String[] tokens = q.split("\\s+");
        Map<String, Integer> recentRank = new HashMap<>();
        if (recents != null) {
            for (int i = 0; i < recents.size(); i++) {
                String b = base(recents.get(i));
                if (!recentRank.containsKey(b)) recentRank.put(b, i);
            }
        }
        final Map<String, Integer> score = new HashMap<>();
        final Map<String, Integer> order = new HashMap<>();
        for (Index idx : indexes) {
            if (idx == null) continue;
            for (int i = 0; i < idx.emoji.length; i++) {
                int s = keyScore(idx.keys[i], idx.words[i], q, tokens);
                if (s <= 0) continue;
                String em = idx.emoji[i];
                Integer old = score.get(em);
                if (old == null || s > old) score.put(em, s);
                if (!order.containsKey(em)) order.put(em, i);
            }
        }
        if (extra != null && !extra.isEmpty()) {
            score.put(extra, 200);
            if (!order.containsKey(extra)) order.put(extra, -1);
        }
        for (Map.Entry<String, Integer> e : score.entrySet()) {
            Integer r = recentRank.get(base(e.getKey()));
            if (r != null) e.setValue(e.getValue() + Math.max(0, 32 - r));
        }
        List<String> out = new ArrayList<>(score.keySet());
        Collections.sort(out, (a, b) -> {
            int c = Integer.compare(score.get(b), score.get(a));
            return c != 0 ? c : Integer.compare(order.get(a), order.get(b));
        });
        // The keyboard's own word list may name an emoji the panel lists with a different
        // variation selector; keep only one of them.
        List<String> result = new ArrayList<>();
        List<String> seen = new ArrayList<>();
        for (String em : out) {
            String b = base(em);
            if (seen.contains(b)) continue;
            seen.add(b);
            result.add(em);
            if (result.size() >= limit) break;
        }
        return result;
    }
}
