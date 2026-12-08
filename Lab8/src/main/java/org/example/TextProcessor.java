package org.example;

import java.util.Map;

public interface TextProcessor {
    Map<String, Long> countWords(String text);

    String wrap(String text, int width);
}
