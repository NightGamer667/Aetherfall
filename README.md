# Aetherfall – The Forgotten Gods

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Early%20Prototype-yellow)
![Type](https://img.shields.io/badge/Type-Text--Based%20RPG-blue)

Aetherfall is a text-based fantasy RPG written in Java 17 and a personal learning project focused on object-oriented programming, reusable game systems and practical Java development.

## Story

A thousand years ago, seven gods ruled Elyndor. Their war shattered the old world in an event known as Aetherfall. The player awakens in a dark forest with no memories except their name. Forgotten powers are beginning to stir again.

## Development progress – December 14, 2026

[Reviewed source snapshot](https://github.com/NightGamer667/Aetherfall/tree/d910267d1758c3f9b3dd8c7d7ad86d0c98777727)

22 Java source files across eight packages, seven enemy types and three potion types.

| System | Status | Current implementation |
|---|---|---|
| Story introduction | Implemented | World background and name prompt |
| Character initialization | Implemented | Name, HP, mana, level, attack damage and starting inventory |
| Entity model | Implemented | Shared enemy attributes and damage |
| Enemy factory | Implemented | Enum-based creation of seven enemy types |
| Enemy scaling | Prototype | Player-relative level; minimum level and stat scaling need refinement |
| Inventory | Prototype | HashMap quantities; positive item additions stack, removal checks stock and deletes empty entries; menu integration pending |
| Potions | Prototype | Three strengths and prices; healing consumes one potion and is capped at 120 HP; a dynamic maxHP attribute and menu integration are pending |
| Combat | Prototype | One reusable combat loop, selected enemy factory, player and enemy damage, zero-HP checks, victory detection and escape; defense and victory feedback pending |
| Exploration | Prototype | Forest menu is connected to Main; victory reopens the forest through a nested method call; persistent game loop pending |
| City and shops | Prototype | Menus and price display; transitions and purchases missing |
| XP, gold and progression | Planned | No reward or progression system |
| Equipment, skills and quests | Planned | Not implemented |
| Save/load | Planned | Not implemented |
| Graphical interface | Future goal | Currently console-based |

**Current playable state:** `Game.Main` displays the introduction, reads the player's name, initializes the character with 90 HP, 0 mana, level 1 and 25 attack damage, adds ten small potions and opens the forest menu. Choosing to continue starts a Goblin fight. Player attacks reduce enemy HP, and surviving enemies counterattack. A defeated enemy ends the combat loop and opens the forest again via a nested method call. The inventory menu currently checks whether a small potion exists rather than displaying all items. This review is based on source inspection, not a build or playtest.

### Latest changes (December 14)

- Added player attack damage and reciprocal combat with HP clamped to zero.
- Prevented defeated enemies from counterattacking; introduced an unfinished `Win` class for victory text.
- Fixed inventory stacking and quantity removal, including deletion of empty entries.
- Potions consume one item and heal up to a fixed cap of 120 HP.

### Current limitations

- Victory returns to the forest through a nested call; a central game loop and a shared `Scanner` are still needed.
- The victory message is not connected, and some combat text and stat output need refinement.
- Defense is a placeholder, and potion use is not accessible from the combat menu.
- Enemy scaling changes level only; a level-1 player can encounter level-0 enemies.
- Gold, XP, rewards, shop transactions and save/load remain planned.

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
├── Fight/
│   ├── Fights.java
│   └── Win.java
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
| Org | 100 | 40 |
| Oger | 100 | 50 |
| Drache (Dragon) | 1000 | 100 |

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
- [x] Connect forest and combat to the main game flow
- [x] Use selected enemy in a single reusable combat loop
- [x] Implement player attacks and enemy defeat detection
- [ ] Add victory feedback and rewards
- [ ] Implement defense and potion use during combat
- [ ] Fix minimum enemy level and add stat scaling
- [ ] Validate input and use one shared Scanner
- [ ] Return to exploration through a persistent game loop rather than nested calls

### Inventory and economy

- [x] HashMap inventory
- [x] Three potion types and basic healing method
- [x] Correct item stacking and removal
- [x] Consume potions and enforce a fixed 120 HP healing cap
- [ ] Add dynamic maximum HP to Player
- [ ] Connect inventory display and potion selection to the game menus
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
- [x] Remove duplicate enemy-specific combat loops
- [ ] Reduce shared static state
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
