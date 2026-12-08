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
    SLAVER;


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
                Goblin goblin = new Orgs();
                goblin.checkPlayerLevel(player);
                return goblin;
            }
            case WOLF -> {
                Wolf wolf = new Wolf();
                wolf.checkPlayerLevel(player);
                return goblin;
            }
            case OGER -> {
                Oger oger = new Oger();
                oger.checkPlayerLevel(player);
                return Oger;
            }
            case THIEF -> {
                Thief thief = new Thief();
                thief.checkPlayerLevel(player);
                return Thief;
            }
            case SLAVER -> {
                Slaver slaver = new Slaver();
                slaver.checkPlayerLevel(player);
                return Slaver;
            }


        }

        return null;
    }


}
