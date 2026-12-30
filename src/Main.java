public class Main
{
    public static void main(String[] args) {
        Warrior arthas = new Warrior(new Weapon("Sword", 10), "Arthas", 1, 0, 100, 10, 5, 0.15, 5);
        Mage jaina = new Mage(new Weapon("Staff", 5), "Jaina", 1, 0, 70, 50, 50, 10, 0.1, 2);
        Archer legalas = new Archer(new Weapon("Longbow", 7), "Legalas", 1, 0, 80, 5, 10, 0.1, 3, 10, 10);
//
//        Attackable[] attackers = {arthas, jaina, legalas};
//        GameCharacter[] party = {arthas, jaina, legalas};
        Warrior monster = new Warrior(new Weapon("Fists", 5), "Monster", 1, 1000, 1000, 10, 5, 0.15, 2);
//
//        int countRounds = 0;
//        boolean isVictory = monster.isDead();
//        int totalDamage = 0;
//
//        for (int i = 0; i < 20; i++) {
//            if (isVictory) break;
//            for (Attackable attacker : attackers) {
//                try {
//                    attacker.attack(monster);
//                    isVictory = monster.isDead();
//                    if (isVictory) break;
//                } catch (IllegalStateException exception) {
//                    System.out.println(exception.getMessage());
//                }
//            }
//            if (!isVictory) {
//                jaina.regenerateMana();
//            }
//            countRounds++;
//        }
//
//        monster.show();
//
//        for (GameCharacter character : party) {
//            if (isVictory) {
//                character.levelUp();
//            }
//            character.show();
//        }
//
//        System.out.println("====================================");
//        System.out.println("BATTLE RESULTS");
//        System.out.println("====================================");
//        System.out.println();
//        System.out.println("RESULT: " + (isVictory?"VICTORY":"DRAW"));
//        System.out.println("ROUNDS: " + countRounds);
//        for (GameCharacter character : party) {
//            System.out.println(character.getName());
//            System.out.println("Damage dealt: " + character.getDamageDealt());
//            System.out.println();
//            totalDamage += character.getDamageDealt();
//        }
//        System.out.println("Total damage: " + totalDamage);

        Party party = new Party("Heroes of Ash", 3);

        try {
            party.addMember(arthas);
//            party.addMember(arthas);
//            party.addMember(null);
            party.addMember(jaina);
//            party.addMember(legalas);
//            party.addMember(monster);
//            System.out.println(party.isEmpty());
//            System.out.println(party.isFull());
//            party.getCharacterByIndex(0).show();
//            System.out.println(party.removeMember(legalas));
//            System.out.println(party.removeMember(legalas));
//            party.addMember(legalas);
            System.out.println(party.getSize());
            System.out.println(party.getAliveMembers());
//            System.out.println(party.getMembers().add(legalas));
//            party.showMembers();
            System.out.println(party.getTotalHelth());
            System.out.println(party.getMaxTotalHelth());
            System.out.println(party.getAverageLevel());
            System.out.println(party.getMostInjuredMember());
            System.out.println(party.isDefeated());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


//        party.showMembers();


    }
}
