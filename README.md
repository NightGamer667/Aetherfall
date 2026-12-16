# Aetherfall -- The Forgotten Gods

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Early%20Prototype-yellow)
![Genre](https://img.shields.io/badge/Genre-Text--Based%20Fantasy%20RPG-blue)

**Aetherfall** is a text-based fantasy RPG written in Java 17. It is a
personal learning project for practicing Java and object-oriented
programming through a small, evolving game. The current version is a
console prototype. A possible long-term goal is a 2D version with
**libGDX**.

> This README describes the code currently present on the `master`
> branch. Several systems are still prototypes or placeholders.

## Story

A thousand years ago, seven gods ruled **Elyndor**: Time, Space, Life,
Death, Creation, Destruction and Chaos. Their conflict caused a
devastating war. Kingdoms fell, civilizations disappeared and the gods
faded from history. This catastrophe became known as **Aetherfall**.

New kingdoms arose from the ruins. Humans, elves, dwarves, demons and
many other races now fight for power, influence and survival. Yet the
old powers have never completely disappeared.

You awaken in a dark forest. You do not know how you got there. Your
memories are gone. All you can remember is your name.

**And your story begins...**

## Latest repository snapshot

  ----------------------------------------------------------------------------------------------------------------------------------------------
  Detail                              Value
  ----------------------------------- ----------------------------------------------------------------------------------------------------------
  Repository                          [NightGamer667/Aetherfall](https://github.com/NightGamer667/Aetherfall)

  Branch                              `master`

  Latest commit                       [`8c9b31d`](https://github.com/NightGamer667/Aetherfall/commit/8c9b31d85432d13fd1f78e3abfb382e9bf877042)

  Commit message                      `fight fix and win text`

  Date                                December 16, 2026

  Language                            Java

  Java source files                   23

  Packages                            8
  ----------------------------------------------------------------------------------------------------------------------------------------------

## Current features

### Player and introduction

-   Displays the introduction and asks the player for a name.
-   Creates a player with **90 HP**, **0 Mana**, **Level 1** and **115
    Damage**.
-   Adds **1,000 gold** and **10 small potions** to the starting
    character.

The starting damage is currently configured as `115` in `Main.java`.
Player attacks use a random range of **115--125** with this setting.
These are the current code values, not a claim that combat is balanced.

### Forest

The forest is the current starting location. Its menu offers:

1.  Continue -- starts a fight against a Goblin.
2.  Turn back -- currently prints the amount of small potions in the
    inventory.
3.  Open inventory -- currently prints whether the player has at least
    one small potion.

Options 2 and 3 are still test behavior, not complete menu systems.

### Combat

The `Fights` class contains the combat loop.

-   The player can attack, choose the unfinished defense option, flee or
    open the exit confirmation.
-   Player attacks deal random damage (115--125 with the current
    starting stats).
-   If the enemy survives the player's attack, it counterattacks using
    its configured damage.
-   Enemy HP is clamped at zero.
-   Defeating an enemy awards **10--29 gold**.
-   The `Win` class prints a victory message containing the defeated
    enemy's name.
-   If player HP reaches zero, the combat loop detects the death and
    ends.

The Forest currently starts encounters with Goblins only. Other enemy
types exist in the enemy factory but are not yet selected by the forest
menu.

### Enemies

Enemy types are represented by the `Enemies` enum and created through
`createMonster`. Enemy classes inherit common attributes from
`Parents.Entity`.

  Enemy      Base HP   Mana   Damage
  -------- --------- ------ --------
  Goblin         100      0       20
  Wolf           100      0       20
  Fairy          100      0       30
  Thief          100      0       30
  Org            100      0       40
  Oger           100      0       50
  Dragon       1,000    120      100

Enemy level adjustment currently uses the player's level minus one, with
a lower limit of zero.

### Inventory and items

The inventory stores item quantities in a `HashMap<items, Integer>`. It
supports adding and stacking items, checking quantities, checking item
ownership, removing quantities and printing the inventory.

### Potions

  Potion     Healing      Price
  -------- --------- ----------
  Small        20 HP   100 gold
  Medium       50 HP   200 gold
  Large       100 HP   400 gold

The `Potion` class contains a use method. It checks whether the player
owns the potion, heals the player, consumes one potion and limits HP to
120. Potion use is not yet connected to the combat menu.

### Gold, shop and exit

-   The `Player` class stores money and provides methods to read, set
    and increase it.
-   Enemy defeats currently grant 10--29 gold.
-   The `Shop` class currently displays the small-potion price; buying
    and selling are not implemented.
-   The `Exit` class ends the Java process with `System.exit(0)`. The
    combat menu asks for confirmation first.

## Development status

  -----------------------------------------------------------------------
  System                              Status
  ----------------------------------- -----------------------------------
  Introduction and player creation    Implemented

  Player attributes and gold          Basic implementation

  Entity base class and enemy factory Implemented

  Goblin encounter in the forest      Implemented

  Basic attack and enemy              Implemented
  counterattack                       

  Random player damage                Implemented

  Enemy defeat detection              Implemented

  Gold reward                         Implemented

  Victory message                     Implemented

  Fleeing                             Implemented

  Inventory stacking, checking and    Implemented
  removal                             

  Inventory output                    Implemented

  Potion definitions and use method   Basic implementation; not connected
                                      to gameplay

  Defense                             Placeholder

  Forest menu                         Basic prototype

  City menu                           Menu text exists; options have no
                                      behavior yet

  Shop                                Displays small-potion price; no
                                      transactions

  Save/load                           Incomplete

  Experience and level progression    Not implemented

  Quests and NPC interactions         Not implemented

  Central game loop                   Not implemented
  -----------------------------------------------------------------------

### Save system note

`Main.java` creates a file named `Save` only if it does not already
exist. It writes the player's name, HP, mana, level and damage.

This is not a complete save system: - Existing save files are not loaded
or updated. - Gold and inventory are not saved. - The save code runs
after the forest call, so it is not reached if the process is terminated
with `System.exit(0)`.

## Project structure

``` text
Aetherfall/
├── Aetherfall_100_Uebungsaufgaben.xlsx
├── README.md
└── src/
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
    ├── Game/
    │   ├── Exit.java
    │   └── Main.java
    ├── Items/
    │   ├── Potion.java
    │   └── items.java
    ├── Locations/
    │   ├── Forest.java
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
        └── Player.java
```

## Getting started

### Requirements

-   JDK 17 or newer
-   IntelliJ IDEA or another Java IDE

### Run with IntelliJ IDEA

1.  Clone or download the repository.
2.  Open the project in IntelliJ IDEA.
3.  Set the Project SDK to Java 17 or newer.
4.  Ensure that `src` is marked as the Sources Root if IntelliJ has not
    detected it automatically.
5.  Open `src/Game/Main.java`.
6.  Run the `main` method.

``` bash
git clone https://github.com/NightGamer667/Aetherfall.git
```

There is currently no Maven or Gradle build configuration in the
repository.

## Roadmap

### Core gameplay

-   [x] Create player and enemy entity classes
-   [x] Add an enum-based enemy factory
-   [x] Implement the basic combat loop
-   [x] Add random player attack damage
-   [x] Add enemy counterattacks and defeat detection
-   [x] Add fleeing
-   [x] Add basic gold rewards
-   [x] Add a victory message
-   [ ] Implement defense
-   [ ] Add potion use during combat
-   [ ] Improve input validation
-   [ ] Build a central game loop

### Inventory and economy

-   [x] Store items in a `HashMap`
-   [x] Stack item quantities
-   [x] Remove items and clear entries at zero
-   [x] Print inventory contents and quantities
-   [x] Define potion healing values and prices
-   [x] Add a player gold balance
-   [ ] Build a complete inventory menu
-   [ ] Implement buying and selling
-   [ ] Add weapons, armor and equipment
-   [ ] Add a dynamic maximum HP value

### World and technical goals

-   [x] Write the introductory story
-   [x] Add a basic forest menu
-   [x] Create basic city and shop classes
-   [ ] Connect locations and their menus
-   [ ] Add experience, levels, quests and NPCs
-   [ ] Implement complete save/load functionality
-   [ ] Add automated tests
-   [ ] Explore a 2D version with libGDX

## Learning goals

Aetherfall is a practical Java learning project. Its current code gives
practice with:

-   Classes, objects, constructors and methods
-   Object-oriented programming and inheritance
-   Enums and switch statements
-   Collections (`HashMap`)
-   Loops and conditional logic
-   Random number generation
-   File writing
-   Package and class organization
-   Debugging and Git version control

------------------------------------------------------------------------

Developed by [NightGamer667](https://github.com/NightGamer667).

*Aetherfall is a personal learning project and is still under active
development.*
