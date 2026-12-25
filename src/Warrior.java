class Warrior extends GameCharacter implements Attackable {
    private int strength;
    private int agility;

    public Warrior(Weapon weapon, String name, int level, int health, int maxHealth, int strength, int agility, double criticalChance, int armour) {
        super(weapon, name, level, health, maxHealth, criticalChance, armour);
        if (strength <= 0 || agility <= 0) throw new IllegalArgumentException("All attributes can be positive");
        this.strength = strength;
        this.agility = agility;
    }

    public int getStrength() {
        return this.strength;
    }

    public int getAgility() {
        return this.agility;
    }


    private int physicalDamage(int weaponDamage) {
        if (weaponDamage < 0) throw new IllegalArgumentException("weaponDamage cannot be negative");
        return this.strength + weaponDamage;
    }

    @Override
    public void attack(GameCharacter target) {
        if (this.canAttack(target)) {
            int physicalDamage = this.physicalDamage(this.getWeapon().getDamage());
            System.out.println("==================================");
            System.out.println(this.getName() + " attacks " + target.getName());
            System.out.println(this.getName() + " deals " + physicalDamage + " damage");
            System.out.println("==================================");
            int healthBefore =  target.getHealth();
            target.defend(physicalDamage);
            int healthAfter = target.getHealth();
            int actualDamage = physicalDamage - healthAfter;
            this.addDealDemage(actualDamage);
        }
    }

    @Override
    protected void increaseClassStats() {
        this.strength += 2;
        this.agility++;
    }

    @Override
    protected void showClassStats() {
        System.out.println("Strength: " + this.strength);
        System.out.println("Agility: " + this.agility);
    }

}