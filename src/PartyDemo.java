public class PartyDemo {
    public static void run() {
        Warrior arthas = new Warrior(new Weapon("Sword", 10), "Arthas", 1, 100, 100, 10, 5, 0.15, 5);
        Mage jaina = new Mage(new Weapon("Staff", 5), "Jaina", 1, 70, 70, 50, 50, 10, 0.1, 2);
        Archer legalas = new Archer(new Weapon("Longbow", 7), "Legalas", 1, 80, 80, 5, 10, 0.1, 3, 10, 10);
        Warrior monster = new Warrior(new Weapon("Fists", 5), "Monster", 1, 1000, 1000, 10, 5, 0.15, 2);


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
            System.out.println(party.getTotalHealth());
            System.out.println(party.getMaxTotalHealth());
            System.out.println(party.getAverageLevel());
            System.out.println(party.getMostInjuredMember());
            System.out.println(party.isDefeated());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
