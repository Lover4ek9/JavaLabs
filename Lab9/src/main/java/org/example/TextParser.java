package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class TextParser {
    private static final Pattern TOKEN = Pattern.compile("[a-zA-Zа-яА-ЯёЁ]+|\\d+|[^\\s]");

    List<Paragraph> parse(String text) {
        List<Paragraph> paragraphs = new ArrayList<>();
        for (String part : text.split("\\R(?:[ \\t]*\\R)+")) {
            String normalized = part.replaceAll("\\s+", " ").trim();
            if (!normalized.isEmpty()) {
                paragraphs.add(parseParagraph(normalized));
            }
        }
        return paragraphs;
    }

    private Paragraph parseParagraph(String text) {
        List<Sentence> sentences = new ArrayList<>();
        List<TextElement> elements = new ArrayList<>();
        Matcher matcher = TOKEN.matcher(text);

        while (matcher.find()) {
            String token = matcher.group();
            if (Character.isLetter(token.charAt(0))) {
                elements.add(new Word(token));
            } else if (Character.isDigit(token.charAt(0))) {
                elements.add(new NumberTextElement(token));
            } else {
                Punctuation punctuation = new Punctuation(token);
                elements.add(punctuation);
                if (punctuation.endsSentence()) {
                    sentences.add(new Sentence(elements));
                    elements = new ArrayList<>();
                }
            }
        }
        if (!elements.isEmpty()) {
            sentences.add(new Sentence(elements));
        }
        return new Paragraph(sentences);
    }
}
