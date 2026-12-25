public class Main
{
    public static void main(String[] args) {
        Warrior arthas = new Warrior(new Weapon("Sword", 10), "Arthas", 1, 100, 100, 10, 5, 0.15, 5);
        Mage jaina = new Mage(new Weapon("Staff", 5), "Jaina", 1, 70, 70, 50, 50, 10, 0.1, 2);
        Archer legalas = new Archer(new Weapon("Longbow", 7), "Legalas", 1, 80, 80, 5, 10, 0.1, 3, 10, 10);

        Attackable[] attackers = {arthas, jaina, legalas};
        GameCharacter[] party = {arthas, jaina, legalas};
        Warrior monster = new Warrior(new Weapon("Fists", 5), "Monster", 1, 1000, 1000, 10, 5, 0.15, 2);

        int countRounds = 0;
        boolean isVictory = false;
        int totalDamage = 0;

        for (int i = 0; i < 20; i++) {
            if (monster.isDead()) {
                isVictory = true;
                break;
            }
            jaina.regenerateMana();
            for (Attackable attacker : attackers) {
                try {
                    attacker.attack(monster);
                    if (monster.isDead()) break;
                } catch (IllegalStateException exception) {
                    System.out.println(exception.getMessage());
                }
            }
            countRounds++;
        }

        monster.show();

        for (GameCharacter character : party) {
            if (monster.isDead()) {
                character.levelUp();
            }
            character.show();
        }

        System.out.println("====================================");
        System.out.println("BATTLE RESULTS");
        System.out.println("====================================");
        System.out.println();
        System.out.println("RESULT: " + (isVictory?"VICTORY":"DRAW"));
        System.out.println("ROUNDS: " + countRounds);
        for (GameCharacter character : party) {
            System.out.println(character.getName());
            System.out.println("Damage dealt: " + character.getDealDamage());
            System.out.println();
            totalDamage += character.getDealDamage();
        }
        System.out.println("Total damage: " + totalDamage);


    }
}
