package org.example.model;

public class MedicPupsik extends Pupsik {
    public MedicPupsik(int id, String name, int health, int strength, Rank rank) {
        super(id, name, health, strength, rank);
    }

    @Override
    public String getType() {
        return "Medic";
    }
}
