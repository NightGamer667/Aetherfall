import Enemies.Goblin;
import Story.Intro;
import player.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        boolean inFight = false;

        Scanner input = new Scanner(System.in);
        Intro intro = new Intro();
        System.out.println(intro.getIntro());
        String name = input.nextLine();
        Player player = new Player(name, 90, 4, 1);

        System.out.println(player.getPlayerStats() + " betritt denn Wald.");
        System.out.println("1. Weitergehen");
        System.out.println("2. Umkehren");
        System.out.println("3. Inventar öffnen");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Ein Goblin erscheint!");
            case 2 -> System.out.println("Du gehst zurück.");
            case 3 -> System.out.println("Dein Inventar ist leer.");
            default -> System.out.println("Ungültige Eingabe!");
        }

        if (choice == 1) {

            Goblin goblin = new Goblin();
            inFight = true;

            while (inFight) {
                System.out.println(player.getPlayerStats());
                System.out.println("was tust du \n ");
                System.out.println("1. Angreifen");
                System.out.println("2. Verteidigen");
                System.out.println("3. Fliehen");

                switch (input.nextInt()) {
                    case 1:
                        System.out.println(goblin.getName() + " Greift an");
                        player.setLivepoints(player.getLivepoints() - 20);
                        System.out.println(player.getName() + " hat nur noch " + player.getLivepoints() + " Lebenspunkte");

                        if (player.getLivepoints() <= 0) {
                            System.out.println("Du bist tot");
                            inFight = false;
                        }
                        break;

                    case 2:
                        System.out.println("Wer muss sich denn Verteidigen...");
                        break;
                    case 3:
                        System.out.println("Schwächling");
                        break;
                }
            }
        }
    }
}
