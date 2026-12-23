package org.example;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NumberServiceTest {
    private final NumberService service = new NumberService();

    @Test
    void parsesNumbersWithDifferentLocales() throws InvalidNumberException {
        assertEquals(12.5, service.parseNumber("12,5", "ru-RU"));
        assertEquals(10.25, service.parseNumber("10.25", "en-US"));
        assertEquals(-2.75, service.parseNumber("-2,75", "de-DE"));
    }

    @Test
    void rejectsIncorrectNumbersAndLocales() {
        assertThrows(InvalidNumberException.class, () -> service.parseNumber("зайчик", "ru-RU"));
        assertThrows(InvalidNumberException.class, () -> service.parseNumber("12,5abc", "ru-RU"));
        assertThrows(InvalidNumberException.class, () -> service.parseNumber("12.5", "ru-RU"));
        assertThrows(InvalidNumberException.class, () -> service.parseNumber("12", "zz-ZZ"));
    }

    @Test
    void rejectsNumbersOutsideDoubleRange() {
        assertThrows(InvalidNumberException.class, () -> service.parseNumber("9".repeat(400), "en-US"));
        assertThrows(InvalidNumberException.class, () -> service.parseNumber("0." + "0".repeat(400) + "1", "en-US"));
        assertThrows(InvalidNumberException.class, () -> service.sum(List.of(Double.MAX_VALUE, Double.MAX_VALUE)));
    }

    @Test
    void readsNumbersAndCalculatesResults() throws IOException, InvalidNumberException {
        List<Double> numbers = service.readNumbers(Path.of("numbers.txt"));
        assertEquals(List.of(12.5, 10.25, -2.75, 4.0), numbers);
        assertEquals(24.0, service.sum(numbers));
        assertEquals(6.0, service.average(numbers));
    }

    @Test
    void rejectsInvalidFileRecords() throws IOException {
        Path file = Files.createTempFile("lab10-", ".txt");
        try {
            Files.writeString(file, "2\n12,5;ru-RU\n");
            assertThrows(InvalidNumberException.class, () -> service.readNumbers(file));
            Files.writeString(file, "1\nзайчик;ru-RU");
            assertThrows(InvalidNumberException.class, () -> service.readNumbers(file));
            Files.writeString(file, "");
            assertThrows(InvalidNumberException.class, () -> service.readNumbers(file));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    @Test
    void reportsMissingFile() {
        InvalidNumberException error = assertThrows(InvalidNumberException.class,
                () -> service.readNumbers(Path.of("missing-numbers.txt")));
        assertInstanceOf(NoSuchFileException.class, error.getCause());
        assertTrue(error.getMessage().contains("missing-numbers.txt"));
        assertThrows(InvalidNumberException.class, () -> service.average(List.of()));
    }
}
