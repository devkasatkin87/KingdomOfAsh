class Weapon {
    private final String name;
    private final int damage;

    public Weapon(String name, int damage) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Weapon name cannot be null or blank");
        if (damage <= 0) throw new IllegalArgumentException("Damage should to be positive");
        this.name = name;
        this.damage = damage;
    }

    public String getName() {
        return this.name;
    }

    public int getDamage() {
        return this.damage;
    }
}