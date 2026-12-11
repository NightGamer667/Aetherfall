package Locations;

import Enemies.Enemies;
import Fight.Fights;
import Game.Main;
import Items.items;
import Story.City;
import Story.Intro;
import player.Inventory;

import java.util.Scanner;

public class Forest {

    public void getForest(){

        //region initialization
        Scanner input = new Scanner(System.in);
        Fights fights = new Fights();

        //endregion



        System.out.println(Main.getPlayer().getName() + " Standort: " + Places.Forest);
        System.out.println("1. Weitergehen");
        System.out.println("2. Umkehren");
        System.out.println("3. Inventar öffnen");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> {fights.startFight(Main.getPlayer(), input, Enemies.Goblin);}
            case 2 -> System.out.println("Potion ammount: " + Main.getPlayer().getInventory().getAmount(items.POTIONS_SMALL));
            case 3 -> System.out.println(Main.getPlayer().getInventory().hasItem(items.POTIONS_SMALL));
            default -> System.out.println("Ungültige Eingabe!");
        }

    }


}
