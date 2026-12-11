package Locations;

import Enemies.Enemies;
import Fight.Fights;
import Game.Main;
import Items.items;
import Story.City;
import Story.Intro;

import java.util.Scanner;

public class Forest {

    public Forest() {

        //region initialization
        Scanner input = new Scanner(System.in);
        Fights fights = new Fights();


        //endregion



        System.out.println(Main.getPlayer() + " Standort: " + Places.Forest);
        System.out.println("1. Weitergehen");
        System.out.println("2. Umkehren");
        System.out.println("3. Inventar öffnen");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> {fights.startFight(Main.getPlayer(), input, Enemies.Goblin, true);}
            case 2 -> System.out.println("Potion ammount: " + Main.getPlayer().getInventory().getAmount(items.POTIONS_SMALL));
            case 3 -> fights.startFight(Main.getPlayer(), input, Enemies.DRAGON, true);
            default -> System.out.println("Ungültige Eingabe!");
        }
    }

}
