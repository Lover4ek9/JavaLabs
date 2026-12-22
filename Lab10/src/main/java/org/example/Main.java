package org.example;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Path path = Path.of("numbers.txt");
        NumberService service = new NumberService();

        try {
            List<Double> numbers = service.readNumbers(path);
            System.out.println("Числа: " + numbers);
            System.out.println("Сумма: " + service.sum(numbers));
            System.out.println("Среднее значение: " + service.average(numbers));
        } catch (NoSuchFileException e) {
            System.out.println("Файл не найден: " + path);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        } catch (InvalidNumberException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        } catch (OutOfMemoryError e) {
            System.err.println("Недостаточно памяти для обработки файла");
        }
    }
}
