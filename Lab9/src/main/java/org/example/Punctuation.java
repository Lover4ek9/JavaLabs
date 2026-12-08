package org.example;

record Punctuation(String value) implements Lexeme {
    boolean endsSentence() {
        return value.equals(".") || value.equals("!") || value.equals("?");
    }
}
