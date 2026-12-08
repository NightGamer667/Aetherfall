package Enemies;

import Parents.Entity;
import player.Player;

public class Goblin extends Entity {


    public Goblin() {
        super("Goblin", 100, 0, 1);
    }

    public void checkPlayerLevel(Player p) {
        if (p.getLevel() >= 1) {
            setLevel(Math.max(0, p.getLevel() - 1));
        }
    }
}
