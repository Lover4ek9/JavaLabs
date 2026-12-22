package org.example.repository;

import org.example.model.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class CsvPupsikRepository implements PupsikRepository {
    private final Path path;

    public CsvPupsikRepository(Path path) {
        this.path = path;
    }

    @Override
    public List<Pupsik> load() throws IOException {
        List<Pupsik> army = new ArrayList<>();
        if (Files.notExists(path)) {
            return army;
        }

        for (String line : Files.readAllLines(path)) {
            try {
                String[] parts = line.split(";", -1);
                if (parts.length != 6) {
                    throw new IllegalArgumentException("Expected 6 fields");
                }
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int health = Integer.parseInt(parts[2]);
                int strength = Integer.parseInt(parts[3]);
                Rank rank = Rank.valueOf(parts[4]);
                Pupsik pupsik;
                if (parts[5].equals("Soldier")) {
                    pupsik = new SoldierPupsik(id, name, health, strength, rank);
                } else if (parts[5].equals("Medic")) {
                    pupsik = new MedicPupsik(id, name, health, strength, rank);
                } else {
                    throw new IllegalArgumentException("Unknown type");
                }
                army.add(pupsik);
            } catch (IllegalArgumentException e) {
                throw new IOException("Invalid CSV record", e);
            }
        }
        return army;
    }

    @Override
    public void save(List<Pupsik> army) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Pupsik p : army) {
            lines.add(p.getId() + ";" + p.getName() + ";" + p.getHealth() + ";"
                    + p.getStrength() + ";" + p.getRank() + ";" + p.getType());
        }
        Path target = path.toAbsolutePath();
        Path temp = Files.createTempFile(target.getParent(), "pupsiks-", ".tmp");
        try {
            Files.write(temp, lines);
            Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
