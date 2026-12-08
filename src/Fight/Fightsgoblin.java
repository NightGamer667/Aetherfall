package Fight;

import Enemies.Enemies;
import Enemies.Goblin;
import Parents.Entity;
import player.Player;
import java.util.Scanner;

public class Fightsgoblin {

    public boolean startFight(Player player, Scanner input) {

        boolean inFight = false;
        int choice = input.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Ein Goblin erscheint!");
            case 2 -> System.out.println("Du gehst zurück.");
            case 3 -> System.out.println("Dein Inventar ist leer.");
            default -> System.out.println("Ungültige Eingabe!");
        }

        if (choice == 1) {

            Entity goblin = Enemies.Goblin.createMonster(player);


            inFight = true;

            while (inFight) {

                System.out.println(player.getPlayerStats());
                System.out.println("\nWas tust du?\n");

                System.out.println("1. Angreifen");
                System.out.println("2. Verteidigen");
                System.out.println("3. Fliehen");

                switch (input.nextInt()) {

                    case 1:
                        System.out.println(goblin.getName() + " greift an");

                        player.setHP(Math.max(0, player.getHP() - 20));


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
        return inFight;
    }
}