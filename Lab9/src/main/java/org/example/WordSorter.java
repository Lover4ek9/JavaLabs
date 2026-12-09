package org.example;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

class WordSorter {
    List<String> sort(List<Paragraph> paragraphs, char letter) {
        List<Word> words = new ArrayList<>();
        for (Paragraph paragraph : paragraphs) {
            for (Sentence sentence : paragraph.sentences()) {
                for (TextElement element : sentence.elements()) {
                    if (element instanceof Word word) {
                        words.add(word);
                    }
                }
            }
        }

        Collator alphabet = Collator.getInstance(Locale.forLanguageTag("ru"));
        alphabet.setStrength(Collator.SECONDARY);
        words.sort((first, second) -> {
            int byCount = Integer.compare(first.countLetter(letter), second.countLetter(letter));
            if (byCount != 0) {
                return byCount;
            }
            return alphabet.compare(first.value(), second.value());
        });

        List<String> result = new ArrayList<>();
        for (Word word : words) {
            result.add(word.value());
        }
        return result;
    }
}
