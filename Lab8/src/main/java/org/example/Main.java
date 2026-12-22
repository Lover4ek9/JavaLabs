package org.example;

public class Main {
    public static void main(String[] args) {
        String text = "зайчик зайчик побегайчик зайчик белый зайчик";
        int width = 16;

        TextProcessor stringProcessor = new StringTextProcessor();
        TextProcessor streamProcessor = new StreamTextProcessor();

        System.out.println("Частота слов через String: " + stringProcessor.countWords(text));
        System.out.println("Частота слов через Stream: " + streamProcessor.countWords(text));
        System.out.println("\nПеренос через String:\n" + stringProcessor.wrap(text, width));
        System.out.println("\nПеренос через Stream:\n" + streamProcessor.wrap(text, width));

        System.out.println("\nСогласные не более чем в двух словах:");
        System.out.println("String: " + stringProcessor.findConsonants(text));
        System.out.println("Stream: " + streamProcessor.findConsonants(text));

        String sentence = "зайчик зайчик побегайчик побежал домой, прыгнул, скокнул и сальтуху сделал!?";
        System.out.println("\nСдвиг слов:");
        System.out.println("Исходное: " + sentence);
        System.out.println("String: " + stringProcessor.shiftWords(sentence));
        System.out.println("Stream: " + streamProcessor.shiftWords(sentence));
    }
}
