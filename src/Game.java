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
                runPlaceholderAction();
            } else if (choice == 5) {
                createCharacter();
            } else if (choice == 6) {
                viewCharacters();
            } else if (choice == 7) {
                exitGame();
            } else {
                System.out.println("Invalid choice. Select a number from 1 to 7.");
            }
        }
        input.close();
    }

    private void displayMenu() {
        System.out.println();
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Create Player");
        System.out.println("2. Choose Game Theme");
        System.out.println("3. View Player");
        System.out.println("4. Start Action");
        System.out.println("5. Create Character");
        System.out.println("6. View Characters");
        System.out.println("7. Exit");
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

    private void runPlaceholderAction() {
        if (player == null) {
            System.out.println("Create a player before starting an action.");
        } else if (player.getGameMode() == null) {
            System.out.println("Choose a game theme before starting an action.");
        } else {
            System.out.println(player.getName() + " prepares for a "
                    + player.getGameMode().getDisplayName() + " adventure!");
            System.out.println("More gameplay features are coming in future weeks.");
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
