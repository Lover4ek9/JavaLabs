package org.example;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntUnaryOperator;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;

public class Main {
    private static final BigDecimal VAT_RATE = new BigDecimal("0.20");

    public static void main(String[] args) throws IOException {
        countCharactersInFile();
        countDigitsInNumber();
        convertPrices();
    }

    private static void countCharactersInFile() throws IOException {
        Path path = Path.of("src/main/resources/text.txt");
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

        char target = 'з';
        CharacterCounter custom = line -> countOccurrences(line, target);
        ToIntFunction<String> standard = line -> countOccurrences(line, target);

        System.out.println("1. Количество символов '" + target + "' в каждой строке:");
        List<Integer> customCounts = new ArrayList<>();
        List<Integer> standardCounts = new ArrayList<>();
        for (String line : lines) {
            customCounts.add(custom.count(line));
            standardCounts.add(standard.applyAsInt(line));
        }
        System.out.println("Свой интерфейс: " + customCounts);
        System.out.println("Стандартный:    " + standardCounts);
    }

    private static void countDigitsInNumber() {
        int x = -20202;
        char digit = '2';
        DigitCounter custom = number -> countOccurrences(Integer.toString(number), digit);
        IntUnaryOperator standard = number -> countOccurrences(Integer.toString(number), digit);

        int customCount = custom.count(x);
        int standardCount = standard.applyAsInt(x);

        System.out.println("\n2. Количество цифр " + digit + " в числе " + x + ":");
        System.out.println("Свой интерфейс: " + customCount);
        System.out.println("Стандартный:    " + standardCount);
    }

    private static void convertPrices() {
        List<BigDecimal> prices = List.of(new BigDecimal("100.00"),
                new BigDecimal("249.99"), new BigDecimal("12.50"));
        PriceConverter custom = price -> withVat(price);
        UnaryOperator<BigDecimal> standard = price -> withVat(price);

        List<BigDecimal> customPrices = new ArrayList<>();
        List<BigDecimal> standardPrices = new ArrayList<>();
        for (BigDecimal price : prices) {
            customPrices.add(custom.convert(price));
            standardPrices.add(standard.apply(price));
        }

        System.out.println("\n3. Цены с НДС (ставка для примера: "
                + VAT_RATE.movePointRight(2).stripTrailingZeros().toPlainString() + "%):");
        System.out.println("Свой интерфейс: " + customPrices);
        System.out.println("Стандартный:    " + standardPrices);
    }

    static int countOccurrences(String text, char target) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    static BigDecimal withVat(BigDecimal price) {
        return price.multiply(BigDecimal.ONE.add(VAT_RATE)).setScale(2, RoundingMode.HALF_UP);
    }
}
