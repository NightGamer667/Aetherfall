
package Locations;

import Enemies.Enemies;
import Fight.Fights;
import Items.items;

import java.util.Scanner;

public class Forest {

    public void getForest(Scanner input) {
        Fights fights = new Fights();

        System.out.println(MainMenu.getPlayer().getName()
                + " Standort: " + Places.Forest);
        System.out.println("1. Weitergehen");
        System.out.println("2. Umkehren");
        System.out.println("3. Inventar öffnen");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> fights.startFight(
                    MainMenu.getPlayer(), input, Enemies.Goblin);
            case 2 -> System.out.println("Potion amount: "
                    + MainMenu.getPlayer().getInventory()
                    .getAmount(items.POTIONS_SMALL));
            case 3 -> System.out.println(
                    MainMenu.getPlayer().getInventory()
                            .hasItem(items.POTIONS_SMALL));
            default -> System.out.println("Ungültige Eingabe!");
        }
    }
}
