package org.example.model;

public abstract class Pupsik {
    private final int id;
    private final String name;
    private final int health;
    private final int strength;
    private final Rank rank;

    protected Pupsik(int id, String name, int health, int strength, Rank rank) {
        this.id = id;
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.rank = rank;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getStrength() { return strength; }
    public Rank getRank() { return rank; }

    public abstract String getType();
}
