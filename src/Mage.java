class Mage extends GameCharacter implements Attackable, Healable {
    private int mana;
    private int maxMana;
    private int intelligence;

    private static final int ATTACK_MANA_COST = 10;
    private static final int HEAL_MANA_COST = 15;
    private static final int MANA_REGEN_AMOUNT = 5;

    public Mage(Weapon weapon, String name, int level, int health, int maxHealth, int mana, int maxMana, int intelligence, double criticalChance, int armour) {
        super(weapon, name, level, health, maxHealth, criticalChance, armour);
        if (maxMana <= 0) throw new IllegalArgumentException("maxMana cannot be negative");
        if (mana < 0 || mana > maxMana) throw new IllegalArgumentException("Mana cannot be negative and grater than MAX Mana");
        if (intelligence <= 0) throw new IllegalArgumentException("All attributes can be positive");
        this.mana = mana;
        this.maxMana = maxMana;
        this.intelligence = intelligence;
    }


    public int getMana() {
        return this.mana;
    }

    public int getMaxMana() {
        return this.maxMana;
    }

    private int magicDamage(int spellPower) {
        if (spellPower < 0) throw new IllegalArgumentException("spellPower cannot be negative");
        return this.intelligence * 2 + spellPower;
    }

    @Override
    public void attack(GameCharacter target) {
        if (this.canAttack(target)) {
            if (this.hasEnoughMana(ATTACK_MANA_COST)) {
                int magicDamage = this.magicDamage(this.getWeapon().getDamage());
                System.out.println("==================================");
                System.out.println(this.getName() + " attacks " + target.getName());
                System.out.println(this.getName() + " deals " + magicDamage + " damage");
                System.out.println("==================================");
                target.defend(magicDamage);
                this.spendMana(ATTACK_MANA_COST);
                this.addDealDemage(magicDamage);
            } else {
                throw new IllegalStateException("Not enough mana");
            }
        }

    }

    @Override
    public void heal(GameCharacter target, int amount) {
        if (target == null) throw new NullPointerException("Target cannot be null");
        if (amount <= 0) throw new IllegalArgumentException("amount cannot be negative");
        if (this.isDead()) {
            System.out.println("==================================");
            System.out.println(this.getName() + " is DEAD");
            System.out.println("==================================");
            return;
        } else if (target.isDead()) {
            System.out.println("==================================");
            System.out.println(target.getName() + " has already DEAD");
            System.out.println("==================================");
            return;
        }

        if (this.hasEnoughMana(HEAL_MANA_COST)) {
            System.out.println("==================================");
            System.out.println(this.getName() + " heals " + target.getName());
            System.out.println(this.getName() + " is rising " + amount + " hp");
            System.out.println("==================================");
            target.recoverHealth(amount);
            this.spendMana(HEAL_MANA_COST);
        } else {
            throw new IllegalStateException("Not enough mana");
        }
    }


    public void regenerateMana() {
        this.restoreMana(MANA_REGEN_AMOUNT);
    }

    @Override
    protected void increaseClassStats() {
        this.intelligence++;
        this.maxMana += 5;
        this.mana = this.maxMana;
    }

    @Override
    protected void showClassStats() {
        System.out.println("Mana: " + this.getMana());
        System.out.println("Max Mana: " + this.getMaxMana());
        System.out.println("Intelligence: " + this.intelligence);
    }

    public boolean hasEnoughMana(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        return this.mana >= amount;
    }

    private void spendMana(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        this.mana = Math.max(0, this.mana - amount);
    }

    private void restoreMana(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        this.mana = Math.min(this.maxMana, this.mana + amount);
    }
}