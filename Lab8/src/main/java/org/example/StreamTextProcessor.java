package org.example;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StreamTextProcessor implements TextProcessor {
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
}
