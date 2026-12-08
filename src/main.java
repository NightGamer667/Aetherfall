import Enemies.Enemies;
import Enemies.Goblin;
import Fight.Fights;
import Items.items;
import Locations.Places;
import Story.Intro;
import player.Inventory;
import player.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        boolean inFight = false;

       //region initialization
        Scanner input = new Scanner(System.in);
        Fights fights = new Fights();
        Intro intro = new Intro();
        System.out.println(intro.getIntro());
        String name = input.nextLine();
        Player player = new Player(name, 90, 0, 1);
        Inventory Inv = player.getInventory();
        Inv.addItem(items.POTIONS, 10);
        //endregion



        System.out.println(player.getPlayerStats() + " Standort: " + Places.Forest);
        System.out.println("1. Weitergehen");
        System.out.println("2. Umkehren");
        System.out.println("3. Inventar öffnen");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> {
                fights.startFight(player, input, Enemies.Goblin);
            }
            case 2 -> System.out.println("Potion ammount: " + player.getInventory().getAmount(items.POTIONS));
            case 3 -> System.out.println("Dein Inventar ist leer.");
            default -> System.out.println("Ungültige Eingabe!");
        }


    }
}
