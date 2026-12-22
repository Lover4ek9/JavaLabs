package org.example.service;

import org.example.model.Pupsik;

public interface SortStrategy {
    int compare(Pupsik first, Pupsik second);
}
