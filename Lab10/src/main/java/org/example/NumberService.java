package org.example;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NumberService {
    public List<Double> readNumbers(Path path) throws IOException, InvalidNumberException {
        try {
            return readFileNumbers(path);
        } catch (NoSuchFileException e) {
            throw new InvalidNumberException("Файл не найден: " + path, e);
        } catch (OutOfMemoryError e) {
            throw new InvalidNumberException("Недостаточно памяти для обработки файла", e);
        }
    }

    private List<Double> readFileNumbers(Path path) throws IOException, InvalidNumberException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        if (lines.isEmpty()) {
            throw new InvalidNumberException("Файл пуст");
        }

        int count;
        try {
            count = Integer.parseInt(lines.getFirst().trim());
        } catch (NumberFormatException e) {
            throw new InvalidNumberException("Первая строка должна содержать количество чисел");
        }

        if (count <= 0 || count != lines.size() - 1) {
            throw new InvalidNumberException("Количество записей не совпадает с N");
        }

        List<Double> numbers = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(";", -1);
            if (parts.length != 2) {
                throw new InvalidNumberException("Неверная запись в строке " + (i + 1));
            }
            try {
                numbers.add(parseNumber(parts[0].trim(), parts[1].trim()));
            } catch (InvalidNumberException e) {
                throw new InvalidNumberException("Строка " + (i + 1) + ": " + e.getMessage());
            }
        }
        return numbers;
    }

    public double parseNumber(String text, String localeName) throws InvalidNumberException {
        Locale locale;
        try {
            locale = new Locale.Builder().setLanguageTag(localeName).build();
        } catch (IllegalArgumentException e) {
            throw new InvalidNumberException("Некорректная локаль: " + localeName);
        }

        boolean supported = false;
        for (Locale available : NumberFormat.getAvailableLocales()) {
            if (available.equals(locale.stripExtensions()) && !locale.getLanguage().isEmpty()) {
                supported = true;
                break;
            }
        }
        if (!supported) {
            throw new InvalidNumberException("Неподдерживаемая локаль: " + localeName);
        }

        DecimalFormat format = (DecimalFormat) NumberFormat.getNumberInstance(locale);
        format.setParseBigDecimal(true);
        char separator = format.getDecimalFormatSymbols().getDecimalSeparator();
        char minus = format.getDecimalFormatSymbols().getMinusSign();

        // Простой формат числа без разделителей тысяч: знак, цифры и дробная часть.
        String unsigned = text;
        if (!unsigned.isEmpty() && (unsigned.charAt(0) == minus || unsigned.charAt(0) == '+')) {
            unsigned = unsigned.substring(1);
        }

        int digits = 0;
        int separators = 0;
        for (char symbol : unsigned.toCharArray()) {
            if (Character.isDigit(symbol)) {
                digits++;
            } else if (symbol == separator) {
                separators++;
            } else {
                throw new InvalidNumberException("Некорректное число: " + text);
            }
        }
        if (digits == 0 || separators > 1 || unsigned.charAt(0) == separator
                || unsigned.charAt(unsigned.length() - 1) == separator) {
            throw new InvalidNumberException("Некорректное число: " + text);
        }

        String value = text.startsWith("+") ? text.substring(1) : text;
        ParsePosition position = new ParsePosition(0);
        Number parsed = format.parse(value, position);
        if (!(parsed instanceof BigDecimal decimal) || position.getIndex() != value.length()) {
            throw new InvalidNumberException("Некорректное число: " + text);
        }

        double number = decimal.doubleValue();
        if (!Double.isFinite(number) || (number == 0.0 && decimal.signum() != 0)) {
            throw new InvalidNumberException("Число выходит за допустимые пределы double");
        }
        return number;
    }

    public double sum(List<Double> numbers) throws InvalidNumberException {
        BigDecimal total = BigDecimal.ZERO;
        for (double number : numbers) {
            if (!Double.isFinite(number)) {
                throw new InvalidNumberException("Недопустимое число");
            }
            total = total.add(BigDecimal.valueOf(number));
        }
        double result = total.doubleValue();
        if (!Double.isFinite(result)) {
            throw new InvalidNumberException("Сумма выходит за допустимые пределы double");
        }
        return result;
    }

    public double average(List<Double> numbers) throws InvalidNumberException {
        if (numbers.isEmpty()) {
            throw new InvalidNumberException("Нет чисел для среднего значения");
        }
        return sum(numbers) / numbers.size();
    }
}
