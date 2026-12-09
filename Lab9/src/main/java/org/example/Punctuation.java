package org.example;

record Punctuation(String value) implements TextElement {
    boolean endsSentence() {
        return value.equals(".") || value.equals("!") || value.equals("?");
    }
}
