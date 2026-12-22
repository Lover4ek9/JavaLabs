package org.example.service;

import org.example.model.Pupsik;

public class StrengthSort implements SortStrategy {
    @Override
    public int compare(Pupsik first, Pupsik second) {
        return Integer.compare(second.getStrength(), first.getStrength());
    }
}
