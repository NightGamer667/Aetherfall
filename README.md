# Aetherfall – The Forgotten Gods

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Early%20Prototype-yellow)
![Genre](https://img.shields.io/badge/Genre-Text--Based%20Fantasy%20RPG-blue)

**Aetherfall** is a text-based fantasy RPG written in Java 17. It is a personal learning project for practicing Java and object-oriented programming through a small, evolving game. The current version is a console prototype. A possible long-term goal is a 2D version with **libGDX**.

Several systems are still prototypes or placeholders. This README describes the functionality currently implemented in the source code.

## Story

A thousand years ago, seven gods ruled **Elyndor**: Time, Space, Life, Death, Creation, Destruction and Chaos. Their conflict caused a devastating war. Kingdoms fell, civilizations disappeared and the gods faded from history. This catastrophe became known as **Aetherfall**.

New kingdoms arose from the ruins. Humans, elves, dwarves, demons and many other races now fight for power, influence and survival. Yet the old powers have never completely disappeared.

You awaken in a dark forest. You do not know how you got there. Your memories are gone. All you can remember is your name.

**And your story begins...**

## Current features

### Main menu and player creation

The game starts with a main menu:

1. **Start Game** – displays the introduction, asks for the player's name and creates the character.
2. **Config** – currently displays a maintenance message; configuration options are not implemented yet.
3. **Quit Game** – waits briefly and then exits the application.

The starting character currently has:

| Attribute | Starting value |
|---|---:|
| HP | 90 |
| Mana | 0 |
| Level | 1 |
| Damage | 115 |
| Gold | 1,000 |
| Small potions | 10 |

The player's initial maximum HP, maximum Mana and maximum Damage are initialized from the starting values. The `Player` class also contains a maximum-Level field and getters/setters for the maximum attributes. The starting maximum HP, Mana and Damage are initialized; maximum Level is not initialized yet.

### Forest

The forest is the current starting location. Its menu offers:

1. **Continue** – starts a fight against a Goblin.
2. **Turn back** – currently prints the number of small potions in the inventory.
3. **Open inventory** – currently prints whether the player owns at least one small potion.

The second and third options are still basic test behavior rather than complete location or inventory menus.

### Combat

The `Fights` class contains the combat loop.

- The player can attack, choose the unfinished defense option, view the inventory, flee or exit.
- Player attacks deal random damage from the current Damage value through Damage + 10. With the starting Damage of 115, this means **115–125 damage**.
- If the enemy survives the player's attack, it counterattacks using its configured damage.
- Enemy HP is clamped at zero.
- Defeating an enemy awards **10–29 gold**.
- The `Win` class prints a victory message containing the defeated enemy's name.
- If player HP reaches zero or below, the combat loop detects the defeat and ends.
- The inventory option currently displays the inventory; using items directly from the combat menu is not implemented yet.

The forest currently starts encounters with Goblins only. Other enemy types exist in the enemy factory but are not yet selected by the forest menu.

### Enemies

Enemy types are represented by the `Enemies` enum and created through `createMonster`. Enemy classes inherit common attributes and behavior from `Parents.Entity`.

| Enemy | Base HP | Mana | Damage |
|---|---:|---:|---:|
| Goblin | 100 | 0 | 20 |
| Wolf | 100 | 0 | 20 |
| Fairy | 100 | 0 | 30 |
| Thief | 100 | 0 | 30 |
| Org | 100 | 0 | 40 |
| Oger | 100 | 0 | 50 |
| Dragon | 1,000 | 120 | 100 |

Enemy level adjustment currently sets the enemy level to the player's level minus one, with a lower limit of zero.

### Inventory and items

The inventory stores item quantities in a `HashMap<items, Integer>`. It currently supports:

- Adding items and stacking quantities.
- Checking the quantity of a specific item.
- Checking whether the player owns an item.
- Removing a requested quantity when enough items are available.
- Displaying the inventory with numbered entries.

The inventory has both `removeItem()` and `useItem()` methods. Item consumption is still being refined: `useItem()` does not currently return whether the operation succeeded, and its handling of insufficient quantities and zero amounts needs further improvement.

### Potions and effects

The `items` enum currently defines three potion types:

| Potion | Healing strength | Price |
|---|---:|---:|
| Small Potion | 20 HP | 100 gold |
| Potion | 50 HP | 200 gold |
| High-Potion | 100 HP | 400 gold |

The project contains `Potion` and `Effect` classes derived from `ItemMaster`. The `Effect` class has a basic healing method. It currently checks only whether at least one matching item exists, calls `useItem()` with the requested amount and then applies the healing effect once. Therefore, requesting multiple potions does not apply the effect multiple times, and healing may still happen even if the requested quantity could not be consumed. The effect system is still under development and is not connected to the combat menu. The separate `Potion.getUsed()` method also needs work: its `Level` field is not initialized before use.

### Level and maximum HP

The `Player` class stores current HP as well as a separate `maxHP` value. The `Level` class calculates a level-dependent HP limit using the player's base maximum HP.

Current HP bonuses are defined for levels 1 through 9:

| Level | Bonus to base maximum HP |
|---:|---:|
| 1 | +0 |
| 2 | +50 |
| 3 | +80 |
| 4 | +120 |
| 5 | +170 |
| 6 | +200 |
| 7 | +230 |
| 8 | +280 |
| 9 | +310 |

With the current starting maximum of 90 HP, the calculated maximum is 90 HP at level 1 and 400 HP at level 9. Levels outside the defined range currently return zero, so this system still needs to be expanded and validated. Experience points and automatic level progression are not implemented yet.

### Gold, city, shop and exit

- The `Player` class stores money and provides methods to read, set and increase it.
- Enemy defeats currently grant 10–29 gold.
- The `Shop` class displays the small-potion price; buying and selling are not implemented.
- The `City` class displays options for the shop, inn and returning to the forest, but those menu actions do not have behavior yet.
- The `Exit` class ends the Java process with `System.exit()`.
- The main menu includes a basic quit option, and the combat menu asks for confirmation before exiting.

## Development status

| System | Status |
|---|---|
| Story introduction and player creation | Implemented |
| Main menu | Basic implementation |
| Configuration menu | Placeholder |
| Player attributes and gold | Basic implementation |
| Maximum player attributes | Fields and initial values implemented |
| Entity base class and enemy factory | Implemented |
| Goblin encounter in the forest | Implemented |
| Basic attack and enemy counterattack | Implemented |
| Random player damage | Implemented |
| Enemy defeat detection | Implemented |
| Gold reward | Implemented |
| Victory message | Implemented |
| Fleeing | Implemented |
| Inventory stacking and quantity checks | Implemented |
| Inventory removal and display | Basic implementation |
| Potion definitions | Implemented |
| Potion/effect handling | Prototype; not connected to combat |
| Level-dependent maximum HP | Partial; currently defined for levels 1–9 |
| Defense | Placeholder |
| Forest menu | Basic prototype |
| City menu | Menu text exists; options are unfinished |
| Shop | Displays small-potion price; no transactions |
| Save/load | Incomplete |
| Experience and level progression | Not implemented |
| Quests and NPC interactions | Not implemented |
| Complete central game loop | Not implemented |

### Save system note

`MainMenu.java` creates a file named `Save` only if it does not already exist. It writes the player's name, HP, Mana, Level and Damage.

This is not a complete save system yet:

- Existing save files are not loaded or updated.
- Gold and inventory are not saved.
- Maximum attributes are not saved.
- The save code runs after the forest call returns, so it may not be reached if the application exits first.

## Project structure

```text
Aetherfall/
├── Aetherfall_100_Uebungsaufgaben.xlsx
├── README.md
└── src/
    ├── Enemies/
    │   ├── Dragon.java
    │   ├── Enemies.java
    │   ├── Fairy.java
    │   ├── Goblin.java
    │   ├── Oger.java
    │   ├── Orgs.java
    │   ├── Thief.java
    │   └── Wolf.java
    ├── Fight/
    │   ├── Fights.java
    │   └── Win.java
    ├── Game/
    │   ├── Config.java
    │   ├── Exit.java
    │   └── Main.java
    ├── Items/
    │   ├── Effect.java
    │   ├── Potion.java
    │   └── items.java
    ├── Locations/
    │   ├── Forest.java
    │   ├── MainMenu.java
    │   ├── Places.java
    │   └── Shop.java
    ├── Parents/
    │   ├── Entity.java
    │   └── ItemMaster.java
    ├── Story/
    │   ├── City.java
    │   └── Intro.java
    └── player/
        ├── Inventory.java
        ├── Level.java
        └── Player.java
```

## Getting started

### Requirements

- JDK 17 or newer
- IntelliJ IDEA or another Java IDE

### Run with IntelliJ IDEA

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Set the Project SDK to Java 17 or newer.
4. Ensure that `src` is marked as the Sources Root if IntelliJ has not detected it automatically.
5. Open `src/Game/Main.java`.
6. Run the `main` method.

```bash
git clone https://github.com/NightGamer667/Aetherfall.git
```

There is currently no Maven or Gradle build configuration in the repository.

## Roadmap

### Core gameplay

- [x] Create player and enemy entity classes
- [x] Add an enum-based enemy factory
- [x] Implement the basic combat loop
- [x] Add random player attack damage
- [x] Add enemy counterattacks and defeat detection
- [x] Add fleeing
- [x] Add basic gold rewards
- [x] Add a victory message
- [ ] Implement defense
- [ ] Allow the player to use items during combat
- [ ] Improve input validation
- [ ] Build a complete central game loop

### Inventory and character progression

- [x] Store items in a `HashMap`
- [x] Stack item quantities
- [x] Check and remove item quantities
- [x] Print inventory contents and quantities
- [x] Define potion strengths and prices
- [x] Add a player gold balance
- [ ] Finish reliable item consumption and effect handling
- [ ] Complete dynamic maximum HP for all levels
- [ ] Add experience points and level progression
- [ ] Build a complete inventory menu
- [ ] Implement buying and selling
- [ ] Add weapons, armor and equipment

### World and technical goals

- [x] Write the introductory story
- [x] Add a basic main menu
- [x] Add a basic forest menu
- [x] Create basic city and shop classes
- [ ] Connect locations and their menus
- [ ] Implement complete save/load functionality
- [ ] Add automated tests
- [ ] Explore a 2D version with libGDX

## Learning goals

Aetherfall is a practical Java learning project. Its current code gives practice with:

- Classes, objects, constructors and methods
- Object-oriented programming, inheritance and composition
- Enums and switch statements
- Collections (`HashMap`)
- Loops and conditional logic
- Random number generation
- Return values and method design
- File writing
- Package and class organization
- Debugging and Git version control

---

Developed by [NightGamer667](https://github.com/NightGamer667).

*Aetherfall is a personal learning project and is still under active development.*
