package org.example;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class StringTextProcessor implements TextProcessor {
    @Override
    public Map<String, Long> countWords(String text) {
        Map<String, Long> counts = new LinkedHashMap<>();
        String[] words = text.toLowerCase(Locale.ROOT).split("[^a-zA-Zа-яА-ЯёЁ]+");
        for (String word : words) {
            if (!word.isEmpty()) {
                counts.put(word, counts.getOrDefault(word, 0L) + 1);
            }
        }
        return counts;
    }

    @Override
    public String wrap(String text, int width) {
        LineWrapper wrapper = new LineWrapper(width);
        for (String word : text.split("\\s+")) {
            if (!word.isEmpty()) {
                wrapper.addWord(word);
            }
        }
        return wrapper.finish();
    }
}
