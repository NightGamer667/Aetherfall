package Fight;

import Enemies.Enemies;
import Parents.Entity;
import player.Player;
import java.util.Scanner;

public class Fights {

    public void startFight(Player player, Scanner input, Enemies enemies) {

        if (enemies == Enemies.Goblin) {
            boolean inFight = true;

            System.out.println("Ein "+ enemies.name() +" erscheint!");

            Entity enti = Enemies.Goblin.createMonster(player);
            while (inFight) {

                System.out.println(player.getPlayerStats());
                System.out.println("\nWas tust du?\n");

                System.out.println("1. Angreifen");
                System.out.println("2. Verteidigen");
                System.out.println("3. Fliehen");

                switch (input.nextInt()) {

                    case 1:
                        System.out.println(enti.getName() + " greift an");

                        player.setHP(Math.max(0, player.getHP() - enti.getDamage()));


                        System.out.println(player.getName()
                                + " hat nur noch "
                                + player.getHP()
                                + " Lebenspunkte");

                        if (player.getHP() == 0) {
                            System.out.println("Du bist tot");
                            inFight = false;
                        }
                        break;

                    case 2:
                        System.out.println("Wer muss sich denn verteidigen...");
                        break;

                    case 3:
                        System.out.println("Schwächling");
                        inFight = false;
                        break;
                }
            }


        }
    }
}