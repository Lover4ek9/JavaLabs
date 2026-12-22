package org.example.repository;

import org.example.model.Pupsik;
import java.io.IOException;
import java.util.List;

public interface PupsikRepository {
    List<Pupsik> load() throws IOException;
    void save(List<Pupsik> army) throws IOException;
}
