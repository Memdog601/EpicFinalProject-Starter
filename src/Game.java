import java.util.ArrayList;
import java.util.Scanner;

/** Controls the game menu, player, and character collection. */
public class Game {
    private final Scanner input;
    private final ArrayList<Character> characters;
    private Player player;
    private boolean running;

    public Game() {
        input = new Scanner(System.in);
        characters = new ArrayList<>();
        running = true;
    }

    public void start() {
        Utils.printHeader("Welcome to the Java EPIC Final Project");
        try {
        while (running) {
            displayMenu();
            int choice = Utils.readInt(input, "Enter your choice: ");
            if (choice == 1) {
                createPlayer();
            } else if (choice == 2) {
                chooseGameMode();
            } else if (choice == 3) {
                viewPlayer();
            } else if (choice == 4) {
                runMission();
            } else if (choice == 5) {
                createCharacter();
            } else if (choice == 6) {
                viewCharacters();
            } else if (choice == 9) {
                viewInventory();
            } else if (choice == 8) {
                recoverCharacter();
            } else if (choice == 7) {
                exitGame();
            } else {
                System.out.println("Invalid choice. Select a number from 1 to 9.");
            }
        }
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Input ended. Goodbye!");
        } finally {
            input.close();
        }
    }

    private void displayMenu() {
        System.out.println();
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. Choose Game Theme");
        System.out.println("3. View Player");
        System.out.println("4. Start Mission");
        System.out.println("5. Create Character");
        System.out.println("6. View Characters");
        System.out.println("7. Exit");
        System.out.println("8. Recover Character");
        System.out.println("9. View Inventory");
        System.out.println("================================");
    }

    private void createPlayer() {
        if (player != null) {
            System.out.println("Player already created: " + player.getName());
            return;
        }
        String name = Utils.readNonEmptyString(input, "Enter your player name: ");
        player = new Player(name);
        System.out.println("Welcome, " + player.getName() + "! Your player is ready.");
    }

    private void chooseGameMode() {
        if (player == null) {
            System.out.println("Please create a player first.");
            return;
        }
        System.out.println();
        System.out.println("Choose your game theme:");
        System.out.println("1. Fantasy Dungeon");
        System.out.println("2. Cyber Hacker");
        System.out.println("3. Space Explorer");
        int choice = Utils.readInt(input, "Enter your theme choice: ");
        if (choice == 1) {
            player.setGameMode(GameMode.FANTASY_DUNGEON);
        } else if (choice == 2) {
            player.setGameMode(GameMode.CYBER_HACKER);
        } else if (choice == 3) {
            player.setGameMode(GameMode.SPACE_EXPLORER);
        } else {
            System.out.println("Invalid theme choice. Please select 1, 2, or 3.");
            return;
        }
        System.out.println("Theme selected: " + player.getGameMode().getDisplayName());
    }

    private void viewPlayer() {
        if (player == null) {
            System.out.println("No player exists yet. Choose option 1 first.");
            return;
        }
        player.displayProfile();
    }

    private Character selectCharacter() {
        if (characters.isEmpty()) {
            System.out.println("Create a character using option 5 first.");
            return null;
        }
        viewCharacters();
        int choice = Utils.readInt(input, "Select character number: ");
        if (choice < 1 || choice > characters.size()) {
            System.out.println("Invalid character selection.");
            return null;
        }
        return characters.get(choice - 1);
    }

    private void runMission() {
        Character character = selectCharacter();
        if (character == null) {
            return;
        }
        System.out.println("1. Exploration (20 health, 50 XP)");
        System.out.println("2. Elite Challenge (40 health, 100 XP; power 75+)");
        int choice = Utils.readInt(input, "Choose mission: ");
        Mission mission;
        if (choice == 1) {
            String title = "Exploration";
            if (player != null && player.getGameMode() != null) {
                title = player.getGameMode().getDisplayName() + " Exploration";
            }
            mission = new Mission(title, 20, 50);
        } else if (choice == 2) {
            if (character.getPower() < 75) {
                System.out.println("Elite Challenge requires at least 75 power.");
                return;
            }
            mission = new Mission("Elite Challenge", 40, 100);
        } else {
            System.out.println("Invalid mission selection.");
            return;
        }
        if (!mission.execute(character)) {
            System.out.println("Insufficient health. Recover using option 8.");
            return;
        }
        String reward = choice == 1 ? "Exploration Badge" : "Elite Medal";
        character.addReward(reward);
        Utils.printHeader("MISSION RESULTS");
        System.out.println("Item earned: " + reward);
        System.out.println("Mission: " + mission.getTitle());
        System.out.println("Ability used: " + character.specialAbility());
        System.out.println("Mission completed successfully!");
        System.out.println("XP Earned: " + mission.getXpReward());
        System.out.println("Health Lost: " + mission.getHealthCost());
        Utils.printHeader("UPDATED CHARACTER");
        System.out.println(character.getSummary());
    }

    private void viewInventory() {
        Character character = selectCharacter();
        if (character != null) {
            System.out.println("Inventory: " + character.getInventory());
        }
    }

    private void recoverCharacter() {
        Character character = selectCharacter();
        if (character != null) {
            character.recover();
            System.out.println("Health restored: " + character.getSummary());
        }
    }

    /** Creates a Character using its constructor and stores it in an ArrayList. */
    private void createCharacter() {
        String name = Utils.readNonEmptyString(input, "Enter character name: ");
        int power = Utils.readInt(input, "Enter character power (0 or higher): ");
        if (power < 0) {
            System.out.println("Power cannot be negative. Character not created.");
            return;
        }
        System.out.println("1. Warrior");
        System.out.println("2. Hacker");
        System.out.println("3. Explorer");
        int type = Utils.readInt(input, "Choose character type: ");
        Character character;
        switch (type) {
            case 1:
                character = new Warrior(name, power);
                break;
            case 2:
                character = new Hacker(name, power);
                break;
            case 3:
                character = new Explorer(name, power);
                break;
            default:
                System.out.println("Invalid character type. Character not created.");
                return;
        }
        characters.add(character);
        System.out.println("Character created: " + character.getSummary());
    }

    /** Displays all objects stored in the character collection. */
    private void viewCharacters() {
        Utils.printHeader("SAVED CHARACTERS");
        if (characters.isEmpty()) {
            System.out.println("No characters saved yet. Choose option 5 first.");
            return;
        }
        for (int i = 0; i < characters.size(); i++) {
            System.out.println((i + 1) + ". " + characters.get(i).getSummary());
        }
        System.out.println("Total characters: " + characters.size());
    }

    private void exitGame() {
        System.out.println("Thanks for playing. Goodbye!");
        running = false;
    }
}
