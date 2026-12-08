package org.example;

import java.math.BigDecimal;

@FunctionalInterface
public interface PriceConverter {
    BigDecimal convert(BigDecimal price);
}
