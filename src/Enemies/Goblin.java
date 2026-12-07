package Enemies;

import Parents.Entity;
import player.Player;

public class Goblin extends Entity {

    // public, damit Main den Goblin aus einem anderen Package erstellen kann.
    public Goblin() {
        super("Goblin", 100, 0, 1);
    }

    public void checkPlayerLevel(Player p) {
        if (p.getLevel() >= 1) {
            setLevel(p.getLevel() - 1);
        }
    }
}
