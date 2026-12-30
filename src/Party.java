import java.util.ArrayList;
import java.util.List;

public class Party {
    private final String name;
    private final int maxSize;
    private List<GameCharacter> members;

    public Party(String name, int maxSize) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be null or blank");
        if (maxSize <= 0) throw new IllegalArgumentException("Max size mast be positive");
        members = new ArrayList<>();
        this.name = name;
        this.maxSize = maxSize;
    }

    public void addMember(GameCharacter character) {
        if  (character == null) throw new IllegalArgumentException("Character cannot be null");
        if (members.contains(character)) throw new IllegalStateException("Character already exists");
        if (this.isFull()) throw new IllegalStateException("Max size exceeded");
        members.add(character);
    }

    public boolean removeMember(GameCharacter character) {
        if (character == null) throw new IllegalArgumentException("Character cannot be null");
        return members.remove(character);

    }

    public GameCharacter removeMember(int index) {
        if (index < 0 || index >= members.size()) throw new IndexOutOfBoundsException("Invalid index");
        return members.remove(index);
    }

    public String getName() {
        return name;
    }

    public int getMaxSize() {
        return maxSize;
    }

    public List<GameCharacter> getMembers() {
        return List.copyOf(members);
    }

    public int getSize() {
        return members.size();
    }

    public boolean isEmpty() {
        return members.isEmpty();
    }

    public boolean isFull() {
        return members.size() >= this.maxSize;
    }

    public boolean containsMember(GameCharacter character) {
        return members.contains(character);
    }

    public GameCharacter getCharacterByIndex(int index) {
        return members.get(index);
    }

    public void clearParty() {
        members.clear();
    }

    public void showMembers() {
        for (GameCharacter character : members) character.show();
    }

    public GameCharacter findMemberByName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be null or blank");
        for (GameCharacter character: members) {
            if (character.getName().equalsIgnoreCase(name)) return character;
        }
        return null;
    }

    public List<GameCharacter> getAliveMembers() {
        List<GameCharacter> alive = new ArrayList<>();
        for (GameCharacter character: members) {
            if (!character.isDead())  alive.add(character);
        }
        return alive;
    }

    public int getTotalHelth() {
        int totalHelthCounter = 0;
        for (GameCharacter character: members) {
            totalHelthCounter += character.getHealth();
        }
        return totalHelthCounter;
    }

    public int getMaxTotalHelth() {
        int totalMaxHelthCounter = 0;
        for (GameCharacter character: members) {
            totalMaxHelthCounter += character.getMaxHealth();
        }
        return totalMaxHelthCounter;
    }

    public double getAverageLevel() {
        if (getSize() == 0) return 0.0;
        int totalLevel = 0;
        for (GameCharacter character: members) {
            totalLevel += character.getLevel();
        }
        return (double) totalLevel/members.size();
    }

    public GameCharacter getMostInjuredMember() {
        GameCharacter minCriticalHealthMember = null;
        for (GameCharacter character: members) {
            if (!character.isDead())  minCriticalHealthMember= character;
            break;
        }
        if (minCriticalHealthMember != null) {
            for (GameCharacter character : members) {
                if (character.calculateCriticalHealth() < minCriticalHealthMember.calculateCriticalHealth()) {
                    minCriticalHealthMember = character;
                }
            }
        }
        return minCriticalHealthMember;
    }

    public boolean isDefeated() {
        boolean hasAliveMembers = false;
        for (GameCharacter character: members) {
            if (!character.isDead())  hasAliveMembers = true;
        }
        return hasAliveMembers;
    }

}
