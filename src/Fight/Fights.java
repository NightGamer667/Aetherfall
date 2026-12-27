
package Fight;

import Enemies.Enemies;
import Game.Exit;
import Locations.Forest;
import Parents.Entity;
import player.Player;

import java.util.Random;
import java.util.Scanner;

public class Fights {

    public void startFight(Player player, Scanner input, Enemies enemies) {

        boolean inFight = true;
        Entity enti = enemies.createMonster(player);
        Forest forest = new Forest();
        Random r = new Random();

        System.out.println("Es erscheint ein: " + enti.getEntityStats());

        while (inFight) {

            if (player.getHP() <= 0) {
                System.out.println("Du bist tot");
                break;
            }

            System.out.println(player.getPlayerStats());
            System.out.println("\nWas tust du?\n");

            System.out.println("1. Angreifen");
            System.out.println("2. Verteidigen");
            System.out.println("3. Items");
            System.out.println("4. Fliehen");
            System.out.println("5. Exit");

            switch (input.nextInt()) {

                case 1 -> {
                    int damage = r.nextInt(
                            player.getDamage(),
                            player.getDamage() + 11
                    );

                    enti.setLivepoints(
                            Math.max(0, enti.getLivepoints() - damage)
                    );

                    System.out.println("Du greifst einen "
                            + enti.getName() + " an.");

                    if (enti.getLivepoints() > 0) {
                        System.out.println("Enemie stats: "
                                + enti.getEntityStats());

                        player.setHP(Math.max(
                                0,
                                player.getHP() - enti.getDamage()
                        ));

                    } else {
                        int rMoney = r.nextInt(10, 30);
                        player.addMoney(rMoney);

                        new Win(enti);

                        System.out.println("Du bekommst: " + rMoney + "g\n");
                        System.out.println(player.getMoneyString());

                        forest.getForest(input);
                        inFight = false;
                    }
                }

                case 2 ->
                        System.out.println("Wer muss sich denn verteidigen...");

                case 3 ->
                        player.getInventory().printInventory();

                case 4 -> {
                    System.out.println("Schwächling");
                    inFight = false;
                    forest.getForest(input);
                }

                case 5 -> {
                    System.out.println(
                            "Do you really want to exit? Unsaved data will be lost."
                    );
                    System.out.println("1. Yes");
                    System.out.println("2. No");

                    switch (input.nextInt()) {
                        case 1 -> {
                            System.out.println("Bye bye");
                            new Exit(0);
                        }
                        case 2 -> forest.getForest(input);
                        default -> System.out.println("Ungültige Eingabe!");
                    }
                }

                default ->
                        System.out.println("Ungültige Eingabe!");
            }
        }
    }
}
