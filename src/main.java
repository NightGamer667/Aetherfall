import Enemies.Enemies;
import Fight.Fights;
import Items.Potion;
import Items.items;
import Locations.Places;
import Locations.Shop;
import Parents.ItemMaster;
import Story.City;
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
        City city = new City();
        Shop shop = new Shop();

        //endregion

        //region Intro
        System.out.println(intro.getIntro());
        String name = input.nextLine();
        Player player = new Player(name, 90, 0, 1);
        Inventory Inv = player.getInventory();
        Inv.addItem(items.POTIONS_SMALL, 10);
        //endregion



        System.out.println(player.getPlayerStats() + " Standort: " + Places.Forest);
        System.out.println("1. Weitergehen");
        System.out.println("2. Umkehren");
        System.out.println("3. Inventar öffnen");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> {fights.startFight(player, input, Enemies.Goblin, true);}
            case 2 -> System.out.println("Potion ammount: " + player.getInventory().getAmount(items.POTIONS_SMALL));
            case 3 -> fights.startFight(player, input, Enemies.DRAGON, true);
            default -> System.out.println("Ungültige Eingabe!");
        }


    }
}
