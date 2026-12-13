# Epic Java Final Project

A console-based Java adventure game developed incrementally for ECPI's Java coursework. The application currently supports player profiles, game theme selection, and creation and viewing of multiple characters.

## Week 5 — Final Build

Branch: `week5-final-build`

The final game integrates player profiles, themes, polymorphic characters, missions, health, XP, levels, recovery and inventory. Successful exploration awards an Exploration Badge; elite challenges award an Elite Medal. Option 9 displays the selected character's inventory. Input is validated line by line and end-of-input exits cleanly. State is session-only.

Run from the repository root with a JDK:

```bash
mkdir -p bin
javac -d bin src/*.java
java -cp bin Main
```

Test player creation, theme selection, all three character types, mission rewards, invalid input, recovery and exit. Capture a real running-program screenshot at `screenshots/final-project.png`.

## Week 4 — Game Logic and State Management

**Branch:** `week4-game-logic`

Characters start with 100 health, level 1, and 0 XP. Option 4 starts a mission with a selected character. Exploration costs 20 health and awards 50 XP; Elite Challenge requires 75 power, costs 40 health and awards 100 XP. Every 100 XP increases the character's level. Completed missions are counted, and option 8 restores health to 100. Invalid selections and insufficient health prevent state changes. All progress is held in memory during the current run.

### Test procedure

1. Create a Warrior with power 80 using option 5.
2. Choose option 4, character 1, mission 1. Expect health 80, XP 50, level 1, one completed mission.
3. Repeat exploration. Expect health 60, XP 0, level 2, two completed missions.
4. Choose Elite Challenge. Expect health 20, XP 0, level 3, three completed missions.
5. Try Elite Challenge again; expect rejection and unchanged stats.
6. Choose option 8 and character 1; expect health 100.
7. Choose option 6 to view progress. Capture actual console evidence at `screenshots/week4-progress.png`.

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
| 4 | Start Mission |
| 5 | Create Character |
| 6 | View Characters |
| 7 | Exit |
| 8 | Recover Character |
| 9 | View Inventory |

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

The starter project established the entry point, a console menu, player creation, and theme selection. Players can choose **Fantasy Dungeon**, **Cyber Hacker**, or **Space Explorer**. The original Week 1 Start Action option displayed a theme-based introductory message; Week 4 replaces it with missions.

## Source files

| File | Responsibility |
|---|---|
| `Main.java` | Starts the game |
| `Game.java` | Menu, input flow, player management, and character collection |
| `Character.java` | Character fields, constructor, accessors, and summary |
| `Warrior.java`, `Hacker.java`, `Explorer.java` | Character subclasses with unique abilities |
| `Player.java` | Player name, level, and selected game mode |
| `GameMode.java` | Available game themes |
| `Mission.java` | Mission title, health cost, XP reward, and execution |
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

Future work may expand persistence and additional mission types.
