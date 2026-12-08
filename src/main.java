import Enemies.Goblin;
import Fight.Fightsgoblin;
import Locations.Places;
import Story.Intro;
import player.Inventory;
import player.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        boolean inFight = false;

        Inventory inventory = new Inventory();
        Scanner input = new Scanner(System.in);
        Fightsgoblin fightsgoblin = new Fightsgoblin();
        Intro intro = new Intro();
        System.out.println(intro.getIntro());
        String name = input.nextLine();
        Player player = new Player(name, 90, 0, 1);

        System.out.println(player.getPlayerStats() + " Standort: " + Places.Forest);
        System.out.println("1. Weitergehen");
        System.out.println("2. Umkehren");
        System.out.println("3. Inventar öffnen");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> System.out.println(fightsgoblin.startFight(player, input));
            case 2 -> System.out.println("Du gehst zurück.");
            case 3 -> System.out.println("Dein Inventar ist leer.");
            default -> System.out.println("Ungültige Eingabe!");
        }


    }
}
