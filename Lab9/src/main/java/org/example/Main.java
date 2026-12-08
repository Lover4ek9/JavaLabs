package org.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        Path input = Path.of("input.txt");
        Path output = Path.of("result.txt");
        char letter = args.length == 0 ? 'а' : readLetter(args[0]);

        String text = Files.readString(input, StandardCharsets.UTF_8);
        List<Paragraph> paragraphs = new TextParser().parse(text);
        List<String> words = new WordSorter().sort(paragraphs, letter);
        String result = String.join(" ", words);

        Files.writeString(output, result, StandardCharsets.UTF_8);
        System.out.println("Буква для сортировки: " + letter);
        System.out.println(result);
        System.out.println("Результат записан в " + output.toAbsolutePath());
    }

    private static char readLetter(String argument) {
        if (argument.length() != 1 || !Character.isLetter(argument.charAt(0))) {
            throw new IllegalArgumentException("Передай одну букву");
        }
        return argument.charAt(0);
    }
}
