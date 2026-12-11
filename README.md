# Aetherfall – The Forgotten Gods

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Early%20Prototype-yellow)
![Type](https://img.shields.io/badge/Type-Text--Based%20RPG-blue)

Aetherfall is a text-based fantasy RPG written in Java 17 and a personal learning project focused on object-oriented programming, reusable game systems and practical Java development.

## Story

A thousand years ago, seven gods ruled Elyndor. Their war shattered the old world in an event known as Aetherfall. The player awakens in a dark forest with no memories except their name. Forgotten powers are beginning to stir again.

## Development progress – December 11, 2026

[Reviewed source snapshot](https://github.com/NightGamer667/Aetherfall/tree/f52a386a67fbda92306ad11d9dccad48c4466c87)

21 Java source files across eight packages, seven enemy types and three potion types.

| System | Status | Current implementation |
|---|---|---|
| Story introduction | Implemented | World background and name prompt |
| Character initialization | Implemented | Name, HP, mana, level and starting inventory |
| Entity model | Implemented | Shared enemy attributes and damage |
| Enemy factory | Implemented | Enum-based creation of seven enemy types |
| Enemy scaling | Prototype | Player-relative level; minimum level and stat scaling need refinement |
| Inventory | Prototype | HashMap quantities; stacking and removal need fixes |
| Potions | Prototype | Three strengths and prices; healing method exists, consumption and maximum HP missing |
| Combat | Prototype | Separate class, enemy damage, death and escape; player attacks and correct enemy selection missing |
| Exploration | Prototype | Forest menu and location enum; not connected to entry point |
| City and shops | Prototype | Menus and price display; transitions and purchases missing |
| XP, gold and progression | Planned | No reward or progression system |
| Equipment, skills and quests | Planned | Not implemented |
| Save/load | Planned | Not implemented |
| Graphical interface | Future goal | Currently console-based |

**Current playable state:** `Game.Main` displays the introduction, reads the player's name, initializes the character with 90 HP, 0 mana and level 1, adds ten small potions and then exits. Exploration, combat and shops exist as separate prototypes. This review is based on source inspection, not a build or playtest.

## Project structure

```text
src/
├── Game/Main.java
├── Enemies/
│   ├── Enemies.java
│   ├── Dragon.java
│   ├── Fairy.java
│   ├── Goblin.java
│   ├── Oger.java
│   ├── Orgs.java
│   ├── Thief.java
│   └── Wolf.java
├── Fight/Fights.java
├── Items/
│   ├── items.java
│   └── Potion.java
├── Locations/
│   ├── Forest.java
│   ├── Places.java
│   └── Shop.java
├── Parents/
│   ├── Entity.java
│   └── ItemMaster.java
├── Story/
│   ├── Intro.java
│   └── City.java
└── player/
    ├── Player.java
    └── Inventory.java
```

## Enemy types

| Enemy | Base HP | Base damage |
|---|---:|---:|
| Goblin | 100 | 20 |
| Wolf | 100 | 20 |
| Fairy | 100 | 30 |
| Thief | 100 | 30 |
| Orgs | 100 | 40 |
| Oger | 100 | 50 |
| Dragon | 1000 | 100 |

## Potion types

| Potion | Healing | Listed price |
|---|---:|---:|
| Small | 20 HP | 100 gold |
| Medium | 50 HP | 200 gold |
| Large | 100 HP | 400 gold |

## Roadmap

### Core combat and playable game loop

- [x] Player and enemy models
- [x] Enum-based enemy factory
- [x] Separate combat class
- [x] Enemy damage, player death and escape logic
- [ ] Connect forest and combat to the main game flow
- [ ] Use selected enemy in a single reusable combat loop
- [ ] Implement player attacks, enemy defeat and defense
- [ ] Fix minimum enemy level and add stat scaling
- [ ] Validate input and return to exploration after combat

### Inventory and economy

- [x] HashMap inventory
- [x] Three potion types and basic healing method
- [ ] Correct item stacking and removal
- [ ] Consume potions and enforce maximum HP
- [ ] Gold, combat rewards and trading
- [ ] Weapons, armor and equipment

### World and character progression

- [x] Introductory story
- [x] Forest, city and shop prototypes
- [ ] Persistent exploration loop and location transitions
- [ ] XP, level progression and loot
- [ ] Races, classes and abilities
- [ ] NPCs, dialogue, quests and dungeons

### Technical improvements

- [ ] Improve encapsulation and naming conventions
- [ ] Reduce duplicate logic and shared static state
- [ ] Save and load
- [ ] Automated tests
- [ ] Explore a graphical 2D version with libGDX

## Getting started

Requires JDK 17 or newer. Clone the repository, open it in IntelliJ IDEA, select Java 17 as the project SDK, mark `src` as Sources Root if necessary and run `src/Game/Main.java`.

```bash
git clone https://github.com/NightGamer667/Aetherfall.git
cd Aetherfall
```

Windows (PowerShell):

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java
javac --release 17 -encoding UTF-8 -d out $files.FullName
java -cp out Game.Main
```

Linux / macOS:

```bash
find src -name '*.java' -print0 | xargs -0 javac --release 17 -encoding UTF-8 -d out
java -cp out Game.Main
```

## Learning objectives

Object-oriented programming, inheritance, encapsulation, polymorphism, enums, factory methods, Java collections, object references, control flow, modular design, debugging and Git.

**Recovery note:** The project was reconstructed with the help of ChatGPT when my PC was unavailable. Aetherfall remains my personal Java learning project.

The console currently uses German and some English; documentation is written in English.

Developed by [NightGamer667](https://github.com/NightGamer667).
