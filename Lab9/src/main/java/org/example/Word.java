package org.example;

import java.util.ArrayList;
import java.util.List;

final class Word implements TextElement {
    private final String value;
    private final List<Symbol> symbols = new ArrayList<>();

    Word(String value) {
        this.value = value;
        for (char letter : value.toCharArray()) {
            symbols.add(new Symbol(letter));
        }
    }

    public String value() {
        return value;
    }

    int countLetter(char letter) {
        int count = 0;
        for (Symbol symbol : symbols) {
            if (Character.toLowerCase(symbol.value()) == Character.toLowerCase(letter)) {
                count++;
            }
        }
        return count;
    }
}
