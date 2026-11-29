# Epic Java Final Project

A console-based Java adventure game developed incrementally for ECPI's Java coursework. The application currently supports player profiles, game theme selection, and creation and viewing of multiple characters.

## Week 3 — Inheritance and Polymorphism

**Branch:** `week3-collections`

- Warrior, Hacker, and Explorer extend Character and override specialAbility().
- Menu option 5 accepts name, power, and character type.
- Menu option 6 displays each subclass's unique ability through parent references in ArrayList<Character>.
- Warrior: Power Strike; Hacker: System Breach; Explorer: Treasure Scan.

### Validation

Create three characters using option 5, choosing a different type each time. Select option 6 and confirm that all three abilities and the total count appear. Select 7 to exit. Save an actual screenshot at screenshots/week3-progress.png.

## Week 2 — Classes and Objects Foundation

**Branch:** `week2-core-actions`

Week 2 introduces object-oriented programming and collection management:

- `Character` objects created with a constructor accepting a name and power level.
- Private character fields (`name`, `power`) with getters and setters.
- An `ArrayList<Character>` in `Game` that stores multiple characters during a run.
- Menu option **5** creates a character and validates that power is nonnegative.
- Menu option **6** displays saved characters and their total count.
- Existing player and theme features remain available.

### Main menu

| Option | Action |
|---|---|
| 1 | Create Player |
| 2 | Choose Game Theme |
| 3 | View Player |
| 4 | Start Action (placeholder for future gameplay) |
| 5 | Create Character |
| 6 | View Characters |
| 7 | Exit |

### Week 2 historical example output

```text
Enter your choice: 5
Enter character name: Warrior
Enter character power (0 or higher): 80
Character created: Character: Warrior | Power: 80

Enter your choice: 5
Enter character name: Mage
Enter character power (0 or higher): 95
Character created: Character: Mage | Power: 95

Enter your choice: 6
========================================
SAVED CHARACTERS
========================================
1. Character: Warrior | Power: 80
2. Character: Mage | Power: 95
Total characters: 2
```

The character list is stored **in memory only** and resets when the program exits.

## Week 1 — Foundation

The starter project established the entry point, a console menu, player creation, and theme selection. Players can choose **Fantasy Dungeon**, **Cyber Hacker**, or **Space Explorer**. The Start Action option currently displays a theme-based introductory message rather than full gameplay.

## Source files

| File | Responsibility |
|---|---|
| `Main.java` | Starts the game |
| `Game.java` | Menu, input flow, player management, and character collection |
| `Character.java` | Character fields, constructor, accessors, and summary |
| `Warrior.java`, `Hacker.java`, `Explorer.java` | Character subclasses with unique abilities |
| `Player.java` | Player name, level, and selected game mode |
| `GameMode.java` | Available game themes |
| `Mission.java` | Mission title and completion state; groundwork for future features |
| `Utils.java` | Reusable input validation and console formatting |

## Running the project

1. Open the existing **EpicFinalProject-Starter** project in Eclipse.
2. Keep all `.java` files together in `src` (the default package), as in the current project.
3. Right-click `Main.java` and choose **Run As → Java Application**.
4. Select option 1 to create a player, or option 5 to create characters.
5. Select option 6 to display saved characters; select 7 to exit.

Alternatively, from a terminal with a JDK installed, run from the directory containing the source files:

```bash
javac *.java
java Main
```

## Week 2 validation and submission

Verified in the Eclipse console: creating **Warrior (80)** and **Mage (95)**, listing both saved characters, reporting `Total characters: 2`, and exiting successfully.

Submission checklist:

- [ ] Work is committed on branch `week2-core-actions`
- [ ] At least three commits have been made for Week 2
- [ ] Actual Eclipse screenshot is saved at `screenshots/week2-progress.png`
- [ ] Branch and screenshot are pushed to GitHub
- [ ] Canvas submission includes repository link, branch name, screenshot, and a short progress description

### Suggested progress description

> Expanded the Java game to manage Character objects using an ArrayList. Character fields are private and accessible through getters and setters, and characters are constructed from user input. Added menu options to create and display characters. Tested with two characters and confirmed that both appear in the saved-character list.

## Next steps

Future work may expand missions, inventory, and theme-specific gameplay. These are not implemented as full game features yet.
