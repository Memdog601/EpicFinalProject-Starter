/**
 * Represents a character in the game.
 *
 * Programmers will expand this class in later weeks.
 */
public class Character {

    private String name;
    private int power;
    private int health = 100;
    private int xp = 0;
    private int level = 1;
    private int completedMissions = 0;
    private final java.util.ArrayList<String> inventory = new java.util.ArrayList<>();

    public void addReward(String item) { inventory.add(item); }
    public String getInventory() { return inventory.isEmpty() ? "Empty" : String.join(", ", inventory); }

    public Character(String name, int power) {
        this.name = name;
        this.power = power;
    }

    public String getName() {
        return name;
    }

    public int getPower() {
        return power;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public int getHealth() { return health; }
    public int getXp() { return xp; }
    public int getLevel() { return level; }
    public int getCompletedMissions() { return completedMissions; }

    public void recover() {
        health = 100;
    }

    public boolean finishMission(int healthCost, int reward) {
        if (healthCost < 0 || reward < 0 || health < healthCost) {
            return false;
        }
        health -= healthCost;
        xp += reward;
        while (xp >= 100) {
            xp -= 100;
            level++;
        }
        completedMissions++;
        return true;
    }

    public String specialAbility() {
        return "Basic attack";
    }

    public String getSummary() {
        return getClass().getSimpleName() + ": " + name + " | Power: " + power
                + " | Ability: " + specialAbility()
                + " | Health: " + health + "/100 | XP: " + xp + "/100"
                + " | Level: " + level + " | Completed Missions: " + completedMissions;
    }
}
