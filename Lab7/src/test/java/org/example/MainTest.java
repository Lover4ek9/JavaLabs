package org.example;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
    @Test
    void countsCharactersInText() {
        assertEquals(4, Main.countOccurrences("зайчик зайчик побегайчик зайчик белый зайчик", 'з'));
        assertEquals(0, Main.countOccurrences("побегайчик белый", 'з'));
    }

    @Test
    void countsDigitsInNegativeNumber() {
        DigitCounter counter = number -> Main.countOccurrences(Integer.toString(number), '2');
        assertEquals(3, counter.count(-20202));
    }

    @Test
    void addsVatAndRoundsPrice() {
        assertEquals(new BigDecimal("120.00"), Main.withVat(new BigDecimal("100.00")));
        assertEquals(new BigDecimal("299.99"), Main.withVat(new BigDecimal("249.99")));
    }
}
