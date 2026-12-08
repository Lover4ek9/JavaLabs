package org.example;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TextProcessorTest {
    private static final String TEXT = "зайчик зайчик побегайчик зайчик белый зайчик";
    private final TextProcessor stringProcessor = new StringTextProcessor();
    private final TextProcessor streamProcessor = new StreamTextProcessor();

    @Test
    void countsWords() {
        Map<String, Long> expected = Map.of("зайчик", 4L, "побегайчик", 1L, "белый", 1L);

        assertEquals(expected, stringProcessor.countWords(TEXT));
        assertEquals(expected, streamProcessor.countWords(TEXT));
    }

    @Test
    void returnsEmptyMapWhenThereAreNoWords() {
        assertEquals(Map.of(), stringProcessor.countWords("123, !"));
        assertEquals(Map.of(), streamProcessor.countWords("123, !"));
    }

    @Test
    void wrapsTextToGivenWidth() {
        String expected = "зайчик зайчик\nпобегайчик\nзайчик белый\nзайчик";

        assertEquals(expected, stringProcessor.wrap(TEXT, 16));
        assertEquals(expected, streamProcessor.wrap(TEXT, 16));
    }

    @Test
    void returnsEmptyStringForWhitespaceOnly() {
        assertEquals("", stringProcessor.wrap(" \t\n", 10));
        assertEquals("", streamProcessor.wrap(" \t\n", 10));
    }

    @Test
    void rejectsWidthLessThanOne() {
        assertThrows(IllegalArgumentException.class, () -> stringProcessor.wrap("зайчик", 0));
        assertThrows(IllegalArgumentException.class, () -> streamProcessor.wrap("зайчик", 0));
    }

    @Test
    void rejectsWordLongerThanWidth() {
        assertThrows(IllegalArgumentException.class, () -> stringProcessor.wrap("побегайчик", 4));
        assertThrows(IllegalArgumentException.class, () -> streamProcessor.wrap("побегайчик", 4));
    }
}
