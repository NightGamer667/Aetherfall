package Fight;

import Enemies.Enemies;
import Game.Exit;
import Locations.Forest;
import Parents.Entity;
import player.Player;

import java.io.BufferedWriter;
import java.io.Writer;
import java.util.Random;
import java.util.Scanner;

public class Fights {


    public void startFight(Player player, Scanner input, Enemies enemies) {

        BufferedWriter w;
        boolean inFight = true;
        Entity enti = enemies.createMonster(player);
        Forest forest = new Forest();
        Random r = new Random();


            System.out.println("Es Erscheint ein: " + enti.getEntityStats());


            while (inFight) {

                if (player.getHP() == 0) {
                    System.out.println("Du bist tot");
                    break;

                }


                System.out.println(player.getPlayerStats());
                System.out.println("\nWas tust du?\n");

                System.out.println("1. Angreifen");
                System.out.println("2. Verteidigen");
                System.out.println("3. Fliehen");
                System.out.println("4. Exit");


                switch (input.nextInt()) {


                    case 1:


                        player.getPlayerStats();
                        System.out.println("Du greifst " + enti.getName() + " an");

                        enti.setLivepoints(Math.max(0, enti.getLivepoints() - r.nextInt(player.getDamage(), player.getDamage() + 11)));


                        if (enti.getLivepoints() > 0 ){
                            System.out.println("Enemie stats: " + enti.getEntityStats());
                            player.setHP(Math.max(0, player.getHP() - enti.getDamage()));


                        }else{
                            int rMoney = r.nextInt(10, 30);
                            player.addMoney(rMoney);
                            System.out.println("Du Bekommst: " + rMoney + "\n");

                            System.out.println(player.getMoneyString());

                            player.getPlayerStats();

                            new Win(enti);

                            inFight = false;
                            forest.getForest();
                            break;
                        }



                        break;

                    case 2:
                        System.out.println("Wer muss sich denn verteidigen...");
                        break;

                    case 3:
                        System.out.println("Schwächling");
                        inFight = false;
                        break;
                    case 4:

                        System.out.println("do you really want to exit all not saved data goes away");
                        System.out.println("1. Yes");
                        System.out.println("2. No\n");


                        switch (input.nextInt()){
                            case 1:
                                System.out.println("bye bye");
                                new Exit(0);
                            break;

                            case 2:
                                forest.getForest();
                            break;

                        }

                    break;
                }
            }


        }


}

