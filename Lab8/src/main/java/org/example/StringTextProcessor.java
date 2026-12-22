package org.example;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class StringTextProcessor implements TextProcessor {
    private static final String CONSONANTS = "бвгджзйклмнпрстфхцчшщbcdfghjklmnpqrstvwxyz";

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
    @Override
    public List<Character> findConsonants(String text) {
        String[] words = text.toLowerCase(Locale.ROOT).split("[^a-zA-Zа-яА-ЯёЁ]+");
        List<Character> result = new ArrayList<>();
        for (char consonant : CONSONANTS.toCharArray()) {
            int count = 0;
            for (String word : words) {
                if (word.indexOf(consonant) >= 0) {
                    count++;
                }
            }
            if (count > 0 && count <= 2) {
                result.add(consonant);
            }
        }
        return result;
    }

    @Override
    public String shiftWords(String text) {
        String sentence = text.trim().replaceAll("\\s+", " ");
        String[] parts = sentence.split("[^a-zA-Zа-яА-ЯёЁ]+");
        List<String> words = new ArrayList<>();
        for (String word : parts) {
            if (!word.isEmpty()) {
                words.add(word);
            }
        }
        return WordShifter.shift(sentence, words);
    }
}
