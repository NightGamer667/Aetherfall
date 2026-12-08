package Enemies;


import Parents.Entity;
import player.Player;

public enum Enemies {

    Goblin;


    public Entity createMonster(Player player) {
        switch (this) {
            case Goblin -> {
                Goblin goblin = new Goblin();
                goblin.checkPlayerLevel(player);
                return goblin;
            }


        }

        return null;
    }


}
