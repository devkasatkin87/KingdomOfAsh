abstract class GameCharacter implements Defendable{
    private final String name;
    private int level;
    private int health;
    private int maxHealth;
    private double criticalChance;
    private Weapon weapon;
    private int armour;
    private int damageDealt;

    private static final double CRITICAL_HEALTH_RATIO = 0.3;

    public GameCharacter(Weapon weapon, String name, int level, int health, int maxHealth, double criticalChance, int armour) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be blank");
        if (level <= 0) throw new IllegalArgumentException("Level cannot be negative");
        if (maxHealth <= 0) throw new IllegalArgumentException("maxHealth cannot be negative");
        if (health < 0 || health > maxHealth) throw new IllegalArgumentException("Health should be more than 0 and less than MAX Health");
        if (criticalChance < 0.00 || criticalChance > 1.00 || !Double.isFinite(criticalChance)) throw new IllegalArgumentException("criticalChance should to be equal or grater than 0.00 and less than 1.01");
        if (weapon == null) throw new IllegalArgumentException("weapon cannot be null");
        if (armour < 0) throw new IllegalArgumentException("Armour cannot be negative");
        this.name = name;
        this.level = level;
        this.health = health;
        this.maxHealth = maxHealth;
        this.criticalChance = criticalChance;
        this.weapon = weapon;
        this.armour = armour;
    }

    public String getName() {
        return this.name;
    }

    public int getLevel() {
        return this.level;
    }

    public int getHealth() {
        return this.health;
    }

    public int getMaxHealth() {
        return this.maxHealth;
    }

    public double getCriticalChance() {
        return this.criticalChance;
    }

    public Weapon getWeapon() {
        return this.weapon;
    }

    public int getArmour() {
        return this.armour;
    }

    public int getDamageDealt() {
        return this.damageDealt;
    }

    protected void addDamageDealt(int damage) {
        if (damage < 0) throw new IllegalArgumentException("Damage cannot be negative");
        this.damageDealt += damage;
    }

    private void sufferDamage(int damage) {
        if (damage >= 0) {
            this.health = Math.max(0, this.health - damage);
        }
    }

    public void recoverHealth(int heal) {
        if (this.health > 0 && this.health < maxHealth && heal >= 0) {
            this.health = Math.min(maxHealth, health + heal);
        }
    }

    public boolean isDead() {
        return this.health <= 0;
    }

    public double calculateCriticalHealth() {
        return (double) this.health / this.maxHealth;
    }

    public boolean isCriticalHealth() {
        if (this.isDead()) return false;
        return this.calculateCriticalHealth() < CRITICAL_HEALTH_RATIO;
    }

    @Override
    public void defend(int incomingDamage) {
        int actualDamage = Math.max(0, incomingDamage - this.getArmour());
        this.sufferDamage(actualDamage);
        System.out.println("==================================");
        System.out.println(this.getName() + " get " + actualDamage + " damage");
        System.out.println("==================================");
    }

    private void showBasicStats() {
        System.out.println("----------------------------------");
        System.out.println(this.getName());
        System.out.println("----------------------------------");
        System.out.println("Level: " + this.getLevel());
        System.out.println("Health: " + this.getHealth());
        System.out.println("Max Health: " + this.getMaxHealth());
    }

    protected abstract void showClassStats();

    private void showEquipment() {
        System.out.println("Weapon " + this.getWeapon().getName() + " with " + this.getWeapon().getDamage() + " damage");
        System.out.println("Armour " + this.getArmour());
        System.out.println("Critical Strike Chance: " + this.getCriticalChance()*100 + "%");
    }

    private void showStatus() {
        System.out.println("Is alive?: " + (this.isDead()? "DEAD" : "ALIVE"));
    }

    public final void show() {
        this.showBasicStats();
        this.showClassStats();
        this.showEquipment();
        this.showStatus();
    }

    protected abstract void increaseClassStats();

    private void increaseBasicStats() {
        this.level++;
        this.maxHealth += 10;
        this.health = this.getMaxHealth();
    }

    public final void levelUp() {
        System.out.println("---------------------------------");
        System.out.println("Level Up: " + this.getName());
        System.out.println("---------------------------------");
        this.increaseBasicStats();
        this.increaseClassStats();
    }

    protected final boolean canAttack(GameCharacter target) {
        if (this == target) throw new IllegalArgumentException("Target cannot be this character");
        if (target == null) throw new NullPointerException("Target cannot be null");
        if (this.isDead()) {
            System.out.println("==================================");
            System.out.println(this.getName() + " is DEAD");
            System.out.println("==================================");
            return false;
        } else if (target.isDead()) {
            System.out.println("==================================");
            System.out.println(target.getName() + " has already DEAD");
            System.out.println("==================================");
            return false;
        }
        return true;
    }

    protected final void dealDamage(GameCharacter target, int damage) {
        int healthBefore =  target.getHealth();
        target.defend(damage);
        int healthAfter = target.getHealth();
        int actualDamage = healthBefore - healthAfter;
        this.addDamageDealt(actualDamage);
    }
}