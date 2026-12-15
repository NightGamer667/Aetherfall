# Aetherfall – The Forgotten Gods

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Early%20Prototype-yellow)
![Genre](https://img.shields.io/badge/Genre-Text--Based%20Fantasy%20RPG-blue)

**Aetherfall** is a text-based fantasy RPG written in Java 17. It is a personal learning project focused on practicing Java, object-oriented programming, classes, inheritance, enums, collections and basic game systems.

The game is currently a console prototype. The long-term goal is to develop it further and potentially create a 2D version with **libGDX**.

## Story

A thousand years ago, seven gods ruled the world of **Elyndor**: Time, Space, Life, Death, Creation, Destruction and Chaos.

Their conflict caused a devastating war that shattered the old world. Kingdoms fell, civilizations disappeared and the gods faded from history. This catastrophe became known as **Aetherfall**.

New kingdoms and civilizations rose from the ruins. Humans, elves, dwarves, demons and many other races now struggle for power and survival. But the old powers have never truly disappeared.

You awaken in a dark forest with no memory of how you got there. The only thing you remember is your name.

**And your story begins...**

## Current development status

Based on the latest repository commit: [`c172785`](https://github.com/NightGamer667/Aetherfall/commit/c172785a37d9087a8364b18ea4a23cccc5841822) — December 15, 2026.

Aetherfall currently contains **22 Java source files across eight packages**.

### Implemented

- **Story introduction:** Displays the background of Elyndor and asks the player for a name.
- **Player creation:** Initializes a character with 90 HP, 0 mana, level 1 and 15 base damage.
- **Starting inventory:** Adds 10 small health potions.
- **Gold:** The player starts with 1,000 gold. The `Player` class includes methods to read, set and add money.
- **Entity system:** A shared `Entity` class provides common attributes for enemies.
- **Enemy types:** Seven enemy types are defined and can be created through the `Enemies` enum.
- **Combat:** A reusable combat method handles player attacks, enemy counterattacks, fleeing and defeat detection.
- **Random damage:** Player attacks deal a random amount between 15 and 25 damage with the current starting stats.
- **Enemy information:** The current enemy's name, HP, mana and level can be displayed.
- **Gold rewards:** Defeating an enemy currently awards a random amount between 10 and 29 gold.
- **Inventory management:** Items are stored in a `HashMap`; quantities can be added, checked and removed. Adding an existing item increases its quantity.
- **Inventory output:** The inventory is printed using a `StringBuilder`.
- **Potion data:** Three potion types have defined healing values and prices. The potion-use method consumes one potion and caps healing at 120 HP.
- **Initial file creation:** A file named `Save` is created if it does not already exist. It currently receives the player's name, HP, mana, level and damage.

### Current gameplay flow

1. The introduction is displayed and the player enters a name.
2. The player is initialized with the starting stats, 1,000 gold and 10 small potions.
3. The inventory is printed.
4. The game opens the forest menu.
5. Choosing to continue starts a fight against a Goblin.
6. The player can attack, choose the unfinished defense option or flee.
7. Player attacks deal random damage. If the enemy survives, it counterattacks.
8. Defeating the enemy awards gold and returns to the forest menu.

### In progress / not implemented yet

| System | Current state |
|---|---|
| Save/load | Only initial file creation exists. The game does not load saved data or update the file after gameplay. |
| Inventory menu | The inventory can be printed, but the forest menu does not yet provide a complete item-selection interface. |
| Potion use | The healing method exists, but potion use is not connected to the combat menu. |
| Maximum HP | Potion healing currently uses a fixed limit of 120 HP; the player has no separate `maxHP` attribute yet. |
| Defense | The combat option is currently a placeholder. |
| Victory screen | A `Win` class exists, but its message is not integrated into combat yet. |
| Shops | The shop currently displays the small potion price; buying and selling are not implemented. |
| City | A basic city menu exists, but its options are not connected. |
| Enemy scaling | Enemy level adjustment is rudimentary and still needs balancing. |
| Game loop | Returning from combat currently calls the forest method again instead of using one central game loop. |
| Input handling | Input validation and using one shared `Scanner` throughout the game still need improvement. |

**Save-file note:** The current `Save` file is only an early experiment with file writing. It is not a functioning save system: existing files are not loaded or overwritten, and gold and inventory are not stored.

## Enemy types

| Enemy | Base HP | Base mana | Base damage |
|---|---:|---:|---:|
| Goblin | 100 | 0 | 20 |
| Wolf | 100 | 0 | 20 |
| Fairy | 100 | 0 | 30 |
| Thief | 100 | 0 | 30 |
| Org | 100 | 0 | 40 |
| Oger | 100 | 0 | 50 |
| Dragon (Drache) | 1,000 | 120 | 100 |

The forest currently starts encounters with Goblins. The other enemy types are available through the enemy factory but are not yet selected by the forest menu.

## Items and potions

| Potion | Healing | Listed price |
|---|---:|---:|
| Small | 20 HP | 100 gold |
| Medium | 50 HP | 200 gold |
| Large | 100 HP | 400 gold |

The inventory uses an enum (`Items.items`) as the key and an integer as the quantity. This allows multiple copies of the same item to be stacked.

## Project structure

```text
Aetherfall/
├── src/
│   ├── Game/Main.java
│   ├── Enemies/
│   │   ├── Enemies.java
│   │   ├── Dragon.java
│   │   ├── Fairy.java
│   │   ├── Goblin.java
│   │   ├── Oger.java
│   │   ├── Orgs.java
│   │   ├── Thief.java
│   │   └── Wolf.java
│   ├── Fight/
│   │   ├── Fights.java
│   │   └── Win.java
│   ├── Items/
│   │   ├── items.java
│   │   └── Potion.java
│   ├── Locations/
│   │   ├── Forest.java
│   │   ├── Places.java
│   │   └── Shop.java
│   ├── Parents/
│   │   ├── Entity.java
│   │   └── ItemMaster.java
│   ├── Story/
│   │   ├── City.java
│   │   └── Intro.java
│   └── player/
│       ├── Inventory.java
│       └── Player.java
└── README.md
```

## Getting started

### Requirements

- JDK 17 or newer
- IntelliJ IDEA or another Java IDE

### Run with IntelliJ IDEA

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Set the project SDK to Java 17 or newer.
4. Make sure `src` is marked as the Sources Root if IntelliJ has not detected it automatically.
5. Open `src/Game/Main.java`.
6. Run the `main` method.

```bash
git clone https://github.com/NightGamer667/Aetherfall.git
```

There is currently no Maven or Gradle build configuration in the repository.

## Roadmap

### Core gameplay
- [x] Create the player and enemy entity classes
- [x] Add an enum-based enemy factory
- [x] Implement the basic combat loop
- [x] Add random player attack damage
- [x] Add enemy counterattacks and defeat detection
- [x] Add fleeing
- [x] Add basic gold rewards
- [ ] Finish the victory screen
- [ ] Implement defense
- [ ] Add potion use during combat
- [ ] Add input validation
- [ ] Build a central game loop

### Inventory and economy
- [x] Store items in a `HashMap`
- [x] Stack item quantities
- [x] Remove items and clear entries when their quantity reaches zero
- [x] Print the inventory
- [x] Define potion healing values and prices
- [x] Add a basic player gold balance
- [ ] Add a complete inventory menu
- [ ] Implement buying and selling
- [ ] Add weapons, armor and equipment
- [ ] Add a dynamic maximum HP value

### World and progression
- [x] Write the introductory story
- [x] Add a forest menu
- [x] Create basic city and shop classes
- [ ] Connect locations and their menus
- [ ] Add experience points and level progression
- [ ] Add quests, NPCs and dialogue
- [ ] Add more encounters and locations

### Technical goals
- [x] Split the project into packages and classes
- [ ] Improve encapsulation and naming consistency
- [ ] Use one shared `Scanner`
- [ ] Implement complete save/load functionality
- [ ] Add automated tests
- [ ] Explore a 2D version with libGDX

## Learning goals

This project is also a way to practice Java through a real, evolving application:

- Object-oriented programming
- Classes, objects, constructors and methods
- Inheritance and shared parent classes
- Enums and switch expressions
- Collections (`HashMap`)
- Loops and conditional logic
- Random number generation
- File writing
- Separating game systems into packages
- Debugging and Git version control

---

Developed by [NightGamer667](https://github.com/NightGamer667).

*Aetherfall is a personal learning project and is still under active development.*
