package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.*;
import org.example.repository.PupsikRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PupsikService {
    private static final Logger LOGGER = LogManager.getLogger(PupsikService.class);
    private final PupsikRepository repository;
    private List<Pupsik> army;

    public PupsikService(PupsikRepository repository) throws IOException {
        this.repository = repository;
        army = new ArrayList<>(repository.load());
        Set<Integer> ids = new HashSet<>();
        for (Pupsik p : army) {
            validate(p.getName(), p.getHealth(), p.getStrength(), p.getRank(), p.getType());
            if (p.getId() <= 0 || !ids.add(p.getId())) {
                throw new IOException("Invalid ID in CSV");
            }
        }
        LOGGER.info("Loaded Pupsiks: {}", army.size());
    }

    public List<Pupsik> getAll() {
        LOGGER.debug("Loading army list");
        return List.copyOf(army);
    }

    public void add(String name, int health, int strength, Rank rank, String type) throws IOException {
        validate(name, health, strength, rank, type);
        int id = 1;
        for (Pupsik p : army) {
            if (p.getId() >= id) {
                id = Math.addExact(p.getId(), 1);
            }
        }
        List<Pupsik> updated = new ArrayList<>(army);
        updated.add(create(id, name, health, strength, rank, type));
        save(updated);
        LOGGER.info("Added Pupsik {}", name);
    }

    public void edit(int id, String name, int health, int strength, Rank rank, String type) throws IOException {
        validate(name, health, strength, rank, type);
        List<Pupsik> updated = new ArrayList<>(army);
        updated.set(findIndex(id), create(id, name, health, strength, rank, type));
        save(updated);
        LOGGER.info("Edited Pupsik {}", id);
    }

    public void delete(int id) throws IOException {
        List<Pupsik> updated = new ArrayList<>(army);
        updated.remove(findIndex(id));
        save(updated);
        LOGGER.info("Deleted Pupsik {}", id);
    }

    public List<Pupsik> sort(SortStrategy strategy) {
        List<Pupsik> sorted = new ArrayList<>(army);
        sorted.sort(strategy::compare);
        LOGGER.debug("Army sorted");
        return sorted;
    }

    private void save(List<Pupsik> updated) throws IOException {
        try {
            repository.save(updated);
            army = updated;
        } catch (IOException e) {
            LOGGER.error("Could not save army", e);
            throw e;
        }
    }

    private int findIndex(int id) {
        for (int i = 0; i < army.size(); i++) {
            if (army.get(i).getId() == id) {
                return i;
            }
        }
        LOGGER.warn("Pupsik with ID {} not found", id);
        throw new IllegalArgumentException("Pupsik not found");
    }

    private void validate(String name, int health, int strength, Rank rank, String type) {
        if (name == null || name.isBlank() || name.contains(";") || name.contains("\n") || name.contains("\r")) {
            LOGGER.warn("Invalid name");
            throw new IllegalArgumentException("Enter a name without semicolons or line breaks");
        }
        if (health < 0 || health > 100 || strength < 0 || strength > 100) {
            LOGGER.warn("Characteristics out of range");
            throw new IllegalArgumentException("Health and strength must be between 0 and 100");
        }
        if (rank == null || (!"Soldier".equals(type) && !"Medic".equals(type))) {
            LOGGER.warn("Invalid rank or type");
            throw new IllegalArgumentException("Select a rank and type");
        }
    }

    private Pupsik create(int id, String name, int health, int strength, Rank rank, String type) {
        if (type.equals("Soldier")) {
            return new SoldierPupsik(id, name.trim(), health, strength, rank);
        }
        return new MedicPupsik(id, name.trim(), health, strength, rank);
    }
}
