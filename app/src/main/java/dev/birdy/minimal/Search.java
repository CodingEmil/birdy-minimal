package dev.birdy.minimal;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

// App search. Case, accents and umlauts do not matter ("uber" finds Über, "cafe" finds Café), nor do spaces and
// hyphens ("playstore", "k9"). A label whose start matches beats one where only a later word matches, so "s" puts
// Signal and Spotify before Play Store. A capital inside a word starts a word too: "tube" finds YouTube.
final class Search {
    static final int NONE = -1, START = 0, WORD = 1;
    private static final Pattern MARKS = Pattern.compile("\\p{M}+");

    private Search() {}

    static int rank(String label, String query) {
        String q = plain(query.trim());
        if (q.isEmpty()) return START;
        // Case still counts here, for the capitals inside words.
        String l = strip(label), small = l.toLowerCase(Locale.ROOT);
        if (small.startsWith(q)) return START;
        String joined = letters(q);
        if (!joined.isEmpty() && letters(small).startsWith(joined)) return START;
        for (int i = 1; i < l.length(); i++) {
            if (!startsWord(l, i)) continue;
            if (small.startsWith(q, i) || !joined.isEmpty() && letters(small.substring(i)).startsWith(joined)) return WORD;
        }
        return NONE;
    }

    private static boolean startsWord(String label, int i) {
        char before = label.charAt(i - 1), here = label.charAt(i);
        return !Character.isLetterOrDigit(before) || Character.isLowerCase(before) && Character.isUpperCase(here);
    }

    private static String plain(String s) { return strip(s).toLowerCase(Locale.ROOT); }

    private static String strip(String s) {
        return MARKS.matcher(Normalizer.normalize(s, Normalizer.Form.NFD)).replaceAll("").replace("ß", "ss");
    }

    private static String letters(String s) {
        StringBuilder out = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) if (Character.isLetterOrDigit(s.charAt(i))) out.append(s.charAt(i));
        return out.toString();
    }
}
