package org.example;

import java.util.ArrayList;
import java.util.List;

final class LineWrapper {
    private final int width;
    private final List<String> lines = new ArrayList<>();
    private final StringBuilder currentLine = new StringBuilder();

    LineWrapper(int width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Ширина должна быть больше нуля");
        }
        this.width = width;
    }

    void addWord(String word) {
        if (word.length() > width) {
            throw new IllegalArgumentException("Слово длиннее строки: " + word);
        }
        if (!currentLine.isEmpty() && word.length() > width - currentLine.length() - 1) {
            lines.add(currentLine.toString());
            currentLine.setLength(0);
        }
        if (!currentLine.isEmpty()) {
            currentLine.append(' ');
        }
        currentLine.append(word);
    }

    String finish() {
        if (!currentLine.isEmpty()) {
            lines.add(currentLine.toString());
            currentLine.setLength(0);
        }
        return String.join("\n", lines);
    }
}
