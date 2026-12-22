package org.example;

import java.util.Map;
import java.util.List;

public interface TextProcessor {
    Map<String, Long> countWords(String text);

    String wrap(String text, int width);

    List<Character> findConsonants(String text);

    String shiftWords(String text);
}
