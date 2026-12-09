package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TextProcessingTest {
    private static final String TEXT = "зайчик зайчик побегайчик побежал домой, прыгнул, скокнул и сальтуху сделал!?";

    @Test
    void parsesParagraphsSentencesAndPunctuation() {
        String text = TEXT.replace(" побежал", "! Зайчик\n\nпобежал") + " 21";
        List<Paragraph> paragraphs = new TextParser().parse(text);
        assertEquals(2, paragraphs.size());
        assertEquals(2, paragraphs.get(0).sentences().size());
        assertEquals(new Punctuation(","), paragraphs.get(1).sentences().get(0).elements().get(2));
        assertEquals(new NumberTextElement("21"), paragraphs.get(1).sentences().getLast().elements().getFirst());
    }

    @Test
    void countsLetterIgnoringCase() {
        assertEquals(1, new Word("побежАл").countLetter('а'));
    }

    @Test
    void sortsByLetterCountThenAlphabetAndKeepsDuplicates() {
        List<Paragraph> text = new TextParser().parse(TEXT.replace(" зайчик ", "   зайчик\t"));
        assertEquals(List.of("домой", "и", "прыгнул", "скокнул", "зайчик", "зайчик",
                "побегайчик", "побежал", "сальтуху", "сделал"), new WordSorter().sort(text, 'а'));
    }

    @Test
    void handlesTextWithoutWords() {
        List<Paragraph> text = new TextParser().parse("42 ...");
        assertEquals(List.of(), new WordSorter().sort(text, 'а'));
    }
}
