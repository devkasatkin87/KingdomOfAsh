import java.util.ArrayList;
import java.util.List;

public class Party {
    private final String name;
    private final int maxSize;
    private final List<GameCharacter> members;

    public Party(String name, int maxSize) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be null or blank");
        if (maxSize <= 0) throw new IllegalArgumentException("Max size must be positive");
        members = new ArrayList<>();
        this.name = name;
        this.maxSize = maxSize;
    }

    public void addMember(GameCharacter character) {
        if  (character == null) throw new IllegalArgumentException("Character cannot be null");
        if (members.contains(character)) throw new IllegalArgumentException("Character already exists");
        if (this.isFull()) throw new IllegalStateException("Max size exceeded");
        members.add(character);
    }

    public boolean removeMember(GameCharacter character) {
        if (character == null) throw new IllegalArgumentException("Character cannot be null");
        return members.remove(character);

    }

    public GameCharacter removeMember(int index) {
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

    public GameCharacter getMember(int index) {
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

    public int getTotalHealth() {
        int totalHealthCounter = 0;
        for (GameCharacter character: members) {
            totalHealthCounter += character.getHealth();
        }
        return totalHealthCounter;
    }

    public int getMaxTotalHealth() {
        int totalMaxHealthCounter = 0;
        for (GameCharacter character: members) {
            totalMaxHealthCounter += character.getMaxHealth();
        }
        return totalMaxHealthCounter;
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
        GameCharacter minHealthCharacter = null;
        for (GameCharacter character: members) {
            if (character.isDead()) continue;
            if (minHealthCharacter == null) {
                minHealthCharacter = character;
            } else {
                if (character.getHealthRatio() < minHealthCharacter.getHealthRatio()) {
                    minHealthCharacter = character;
                }
            }
        }
        return minHealthCharacter;
    }

    public boolean isDefeated() {
        for (GameCharacter character: members) {
            if (!character.isDead()) {
                return false;
            }
        }
        return true;
    }

}
