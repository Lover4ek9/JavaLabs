package org.example;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class WordShifter {
    private static final Pattern WORD = Pattern.compile("[a-zA-Zа-яА-ЯёЁ]+");

    static String shift(String sentence, List<String> words) {
        if (words.isEmpty()) {
            return sentence;
        }
        Matcher matcher = WORD.matcher(sentence);
        StringBuilder result = new StringBuilder();
        int index = words.size() - 1;
        while (matcher.find()) {
            matcher.appendReplacement(result, words.get(index));
            index = (index + 1) % words.size();
        }
        matcher.appendTail(result);
        return result.toString();
    }
}
