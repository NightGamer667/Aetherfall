package Fight;

import Enemies.Enemies;
import Locations.Forest;
import Parents.Entity;
import player.Player;
import java.util.Scanner;

public class Fights {


    public void startFight(Player player, Scanner input, Enemies enemies) {

        boolean inFight = true;
        Entity enti = enemies.createMonster(player);
        Forest forest = new Forest();



            System.out.println("Ein "+ enti.getName() +" erscheint!");

            while (inFight) {


                System.out.println(player.getPlayerStats());
                System.out.println("\nWas tust du?\n");

                System.out.println("1. Angreifen");
                System.out.println("2. Verteidigen");
                System.out.println("3. Fliehen");

                switch (input.nextInt()) {

                    case 1:

                        System.out.println(enti.getName() + " greift an");

                        enti.setLivepoints(Math.max(0, enti.getLivepoints() - player.getDamage()));

                        if (enti.getLivepoints() > 0 ){


                            player.setHP(Math.max(0, player.getHP() - enti.getDamage()));

                           player.getPlayerStats();

                        } else {

                            player.getPlayerStats();
                            inFight = false;
                            forest.getForest();


                        }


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

