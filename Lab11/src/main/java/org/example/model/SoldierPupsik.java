package org.example.model;

public class SoldierPupsik extends Pupsik {
    public SoldierPupsik(int id, String name, int health, int strength, Rank rank) {
        super(id, name, health, strength, rank);
    }

    @Override
    public String getType() {
        return "Soldier";
    }
}
