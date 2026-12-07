/** Represents a single mission attempt. */
public class Mission {
    private final String title;
    private final int healthCost;
    private final int xpReward;
    private boolean completed;

    public Mission(String title) {
        this(title, 20, 50);
    }

    public Mission(String title, int healthCost, int xpReward) {
        if (healthCost < 0 || xpReward < 0) {
            throw new IllegalArgumentException("Mission costs and rewards must be nonnegative.");
        }
        this.title = title;
        this.healthCost = healthCost;
        this.xpReward = xpReward;
    }

    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public int getHealthCost() { return healthCost; }
    public int getXpReward() { return xpReward; }

    public void completeMission() { completed = true; }

    public boolean execute(Character character) {
        if (completed || !character.finishMission(healthCost, xpReward)) {
            return false;
        }
        completeMission();
        return true;
    }
}
