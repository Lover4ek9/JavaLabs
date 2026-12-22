package org.example.service;

import org.example.model.Pupsik;

public class HealthSort implements SortStrategy {
    @Override
    public int compare(Pupsik first, Pupsik second) {
        return Integer.compare(second.getHealth(), first.getHealth());
    }
}
