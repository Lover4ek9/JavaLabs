package org.example;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StreamTextProcessor implements TextProcessor {
    private static final String CONSONANTS = "бвгджзйклмнпрстфхцчшщbcdfghjklmnpqrstvwxyz";
    private static final Pattern WORD = Pattern.compile("[a-zA-Zа-яА-ЯёЁ]+");
    private static final Pattern TOKEN = Pattern.compile("\\S+");

    @Override
    public Map<String, Long> countWords(String text) {
        return WORD.matcher(text.toLowerCase(Locale.ROOT)).results()
                .map(MatchResult::group)
                .collect(Collectors.groupingBy(word -> word, LinkedHashMap::new, Collectors.counting()));
    }

    @Override
    public String wrap(String text, int width) {
        LineWrapper wrapper = new LineWrapper(width);
        TOKEN.matcher(text).results()
                .map(MatchResult::group)
                .forEachOrdered(wrapper::addWord);
        return wrapper.finish();
    }
    @Override
    public List<Character> findConsonants(String text) {
        List<String> words = WORD.matcher(text.toLowerCase(Locale.ROOT)).results()
                .map(MatchResult::group)
                .toList();

        return CONSONANTS.chars()
                .mapToObj(value -> (char) value)
                .filter(consonant -> {
                    long count = words.stream()
                            .filter(word -> word.indexOf(consonant) >= 0)
                            .count();
                    return count > 0 && count <= 2;
                })
                .toList();
    }

    @Override
    public String shiftWords(String text) {
        String sentence = text.trim().replaceAll("\\s+", " ");
        List<String> words = WORD.matcher(sentence).results()
                .map(MatchResult::group)
                .toList();
        return WordShifter.shift(sentence, words);
    }
}
