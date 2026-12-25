class Archer extends GameCharacter implements Attackable {
    private int agility;
    private int strength;
    private int arrows;
    private final int maxArrows;

    private final int SPENT_ARROWS_COUNT = 1;

    public Archer(Weapon weapon, String name, int level, int health, int maxHealth, int strength, int agility, double criticalChance, int armour, int arrows, int maxArrows) {
        super(weapon, name, level, health, maxHealth, criticalChance, armour);
        if (arrows < 0 || maxArrows <= 0 || strength <= 0 || agility <= 0) throw new IllegalArgumentException("Attributes must be positive");
        if (arrows > maxArrows) throw new IllegalArgumentException("Arrows cannot be greater than max Arrows");
        this.strength = strength;
        this.agility = agility;
        this.arrows = arrows;
        this.maxArrows = maxArrows;
    }

    public int getAgility() {
        return this.agility;
    }

    public int getStrength() {
        return this.strength;
    }

    public int getArrows() {
        return this.arrows;
    }

    public int getMaxArrows() {
        return this.maxArrows;
    }

    private boolean hasEnoughArrows(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Arrows cannot be negative");
        return amount >= this.arrows;
    }

    private void spendArrows(int amount) {
        if (hasEnoughArrows(amount)) {
            this.arrows = Math.max(0, this.arrows - amount);
        } else {
            throw new IllegalStateException("Not enough arrows");
        }
    }

    private int rangedDamage(int weaponDamage) {
        if (weaponDamage <= 0) throw new IllegalArgumentException("Damage can be positive");
        return this.agility * 2 + weaponDamage;
    }

    @Override
    public void attack(GameCharacter target) {
        if (this.canAttack(target)) {
            spendArrows(this.arrows);
            int rangedDamage = this.rangedDamage(this.getWeapon().getDamage());
            System.out.println("==================================");
            System.out.println(this.getName() + " attacks " + target.getName());
            System.out.println(this.getName() + " deals " + rangedDamage + " damage");
            System.out.println("==================================");
            this.spendArrows(SPENT_ARROWS_COUNT);
            target.defend(rangedDamage);
            this.addDealDemage(rangedDamage);
        }
    }

    @Override
    protected void increaseClassStats() {
        this.strength += 1;
        this.agility += 2;
        this.arrows = maxArrows;
    }

    @Override
    protected void showClassStats() {
        System.out.println("Strength: " + this.strength);
        System.out.println("Agility: " + this.agility);
        System.out.println("Arrows: " + this.arrows);
        System.out.println("Max Arrows: " + this.maxArrows);

    }
}