package Enemies;


import Parents.Entity;
import player.Player;

public enum Enemies {

    Goblin,
    DRAGON,
    ORGS,
    WOLF,
    OGER,
    THIEF,
    Fairy;


    public Entity createMonster(Player player) {
        switch (this) {
            case Goblin -> {
                Goblin goblin = new Goblin();
                goblin.checkPlayerLevel(player);
                return goblin;
            }
            case DRAGON -> {
                Dragon dragon = new Dragon();
                dragon.checkPlayerLevel(player);
                return dragon;
            }
            case ORGS -> {
                Orgs orgs = new Orgs();
                orgs.checkPlayerLevel(player);
                return orgs;
            }
            case WOLF -> {
                Wolf wolf = new Wolf();
                wolf.checkPlayerLevel(player);
                return wolf;
            }
            case OGER -> {
                Oger oger = new Oger();
                oger.checkPlayerLevel(player);
                return oger;
            }
            case THIEF -> {
                Thief thief = new Thief();
                thief.checkPlayerLevel(player);
                return thief;
            }
            case Fairy -> {
                Fairy Fairy = new Fairy();
                Fairy.checkPlayerLevel(player);
                return Fairy;
            }

        }

        return null;
    }



}
