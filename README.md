# Aetherfall

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)
![Type](https://img.shields.io/badge/Type-Text--Based%20RPG-blue)
![Dependencies](https://img.shields.io/badge/Dependencies-Standard%20Java-brightgreen)

Aetherfall is a text-based role-playing game written in Java 17, developed using object-oriented programming and the Java standard library.

I created this project primarily to learn Java from scratch and improve my programming skills through hands-on experience. Rather than only following tutorials, I want to apply what I learn by building my own RPG, experimenting with new concepts, solving problems and improving my code as I progress.

The project also serves as a hands-on learning experience in software development, game mechanics and modular application architecture. The goal is to gradually turn a simple console adventure into an expandable RPG with combat, exploration, character progression and inventory management.

## Features

| Feature | Status |
| --- | --- |
| Character creation and player statistics | Implemented |
| Story introduction and console menus | Implemented |
| Location representation | Implemented |
| Shared entity base class | Implemented |
| Enemy creation through an enum-based factory | Implemented |
| Player-level-based enemy scaling | Initial implementation |
| Inventory backed by a HashMap | Initial implementation |
| Turn-based combat and player damage | Initial implementation |
| Escaping combat and death detection | Implemented |
| Player attacks and enemy defeat | Planned |
| Consumable items and healing | Planned |
| Exploration and location transitions | Planned |

## Project Structure

The project is organized into packages with separate responsibilities.

```text
src/
├── Game.Main.java
├── Enemies/
│   ├── Enemies.java
│   └── Goblin.java
├── Fight/
│   └── Fightsgoblin.java
├── Items/
│   └── items.java
├── Locations/
│   └── Places.java
├── Parents/
│   └── Entity.java
├── Story/
│   └── Intro.java
└── player/
    ├── Player.java
    └── Inventory.java
```

| Component | Responsibility |
| --- | --- |
| `Main` | Initializes the game and handles the main menu. |
| `Entity` | Shared foundation for entity properties and behavior. |
| `Player` | Manages player data, statistics and inventory access. |
| `Enemies` | Creates enemy instances and initializes their level scaling. |
| `Goblin` | Represents a specific enemy type. |
| `Fightsgoblin` | Handles combat interactions and the combat loop. |
| `Inventory` | Stores items and their quantities. |
| `items` | Defines available item types. |
| `Places` | Defines locations in the game world. |
| `Intro` | Provides the introductory story. |

## Core Systems

### Enemy Factory

Enemies are created using an enum-based factory method. Each enemy can be initialized according to the player's level before entering combat.

```java
Entity goblin = Enemies.Goblin.createMonster(player);
```

This approach separates enemy creation from combat logic and provides a foundation for adding more enemy types.

### Inventory System

The inventory uses a `HashMap` with enum keys and integer values to represent item types and quantities.

```java
Inventory inventory = player.getInventory();
inventory.addItem(items.POTIONS, 10);

int amount = inventory.getAmount(items.POTIONS);
```

The inventory API includes methods for adding items, removing items, checking availability, retrieving quantities and displaying the inventory. Quantity management is still being refined.

### Combat System

Combat is currently handled through a console-based loop with selectable actions. The current prototype supports player damage, escaping and player death detection. Player attacks, defense mechanics and additional combat actions are planned.

## Getting Started

### Requirements

- JDK 17 or newer
- Git (optional, for cloning the repository)
- A terminal or a Java IDE such as IntelliJ IDEA

### Run with IntelliJ IDEA

1. Clone or download this repository:

   ```bash
   git clone https://github.com/NightGamer667/Aetherfall.git
   cd Aetherfall
   ```
2. Open the project in IntelliJ IDEA.
3. Set the project SDK to Java 17.
4. Mark the source directory as a Sources Root if necessary.
5. Open `Main.java` and run the `main` method.

### Run from the terminal

If the source files are located under `src/`, run the following commands from the project root.

**Windows (PowerShell)**

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java
javac -encoding UTF-8 -d out $files.FullName
java -cp out Game.Main
```

**Linux / macOS**

```bash
find src -name '*.java' -print0 | xargs -0 javac -encoding UTF-8 -d out
java -cp out Game.Main
```

## Gameplay Preview

An illustrative example of the current German-language console interface:

```text
1. Weitergehen
2. Umkehren
3. Inventar öffnen

> 1

Ein Goblin erscheint!

Was tust du?

1. Angreifen
2. Verteidigen
3. Fliehen
```

## Development Roadmap

### Combat

- [ ] Generalized combat system for different enemy types
- [ ] Player attacks and enemy defeat detection
- [ ] Dynamic damage and defense calculations
- [ ] Healing and consumable items
- [ ] Experience points and combat rewards
- [ ] Additional enemies and boss encounters

### Character and Inventory

- [ ] Complete item stacking and removal logic
- [ ] Weapons and armor
- [ ] Equipment slots
- [ ] Item rarity and attributes
- [ ] Character classes and skills
- [ ] Level progression

### World and Story

- [ ] Persistent game loop
- [ ] Multiple explorable locations
- [ ] NPCs and dialogue
- [ ] Quest system
- [ ] Shops and trading
- [ ] Random encounters and loot

### Technical Improvements

- [ ] Input validation and error handling
- [ ] Save and load system
- [ ] Automated tests
- [ ] Refactoring and reusable game systems

## Learning Objectives

My main goal is to become more confident and independent in Java programming. This project allows me to practice and gradually deepen my understanding of:

- Object-oriented programming (OOP)
- Inheritance, abstraction, encapsulation and polymorphism
- Enums and factory methods
- Java collections and HashMaps
- Object references and method design
- Control flow and game loops
- Debugging and exception handling
- Modular software architecture
- Git and version control

## Development Status

**Recovery note:** The project was reconstructed with the help of ChatGPT when my PC was unavailable. Aetherfall remains my personal Java learning project.

This project is in early development. Some systems are prototypes and may contain bugs or incomplete mechanics. The architecture and features will evolve as development continues.

The current game interface is in German, while this documentation is written in English.

---

Developed by [NightGamer667](https://github.com/NightGamer667) as part of my personal Java learning journey.
