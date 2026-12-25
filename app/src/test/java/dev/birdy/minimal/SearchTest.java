package dev.birdy.minimal;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class SearchTest {
    @Test
    public void startOfLabelBeatsStartOfLaterWord() {
        assertEquals(Search.START, Search.rank("Google Maps", "goo"));
        assertEquals(Search.START, Search.rank("Spotify", "S"));
        assertEquals(Search.WORD, Search.rank("Play Store", "s"));
        assertEquals(Search.WORD, Search.rank("Google Maps", "MAP"));
        assertEquals(Search.WORD, Search.rank("K-9 Mail", "9"));
    }

    @Test
    public void blankQueryMatchesEverything() {
        assertEquals(Search.START, Search.rank("Anything", "  "));
    }

    @Test
    public void accentsAndUmlautsDoNotMatter() {
        assertEquals(Search.START, Search.rank("Übersetzer", "uber"));
        assertEquals(Search.START, Search.rank("Übersetzer", "Üb"));
        assertEquals(Search.WORD, Search.rank("Mein Café", "cafe"));
        assertEquals(Search.START, Search.rank("Straßenbahn", "strass"));
    }

    @Test
    public void spacesAndHyphensDoNotMatter() {
        assertEquals(Search.START, Search.rank("Play Store", "playst"));
        assertEquals(Search.START, Search.rank("K-9 Mail", "k9"));
        assertEquals(Search.WORD, Search.rank("Google Play Store", "playst"));
    }

    @Test
    public void aCapitalInsideAWordStartsAWord() {
        assertEquals(Search.WORD, Search.rank("YouTube", "tube"));
        assertEquals(Search.WORD, Search.rank("WhatsApp", "app"));
        assertEquals(Search.NONE, Search.rank("Youtube", "tube"));
    }

    @Test
    public void middleOfAWordDoesNotMatch() {
        assertEquals(Search.NONE, Search.rank("Google Maps", "aps"));
        assertEquals(Search.NONE, Search.rank("Kamera", "mera"));
    }
}
