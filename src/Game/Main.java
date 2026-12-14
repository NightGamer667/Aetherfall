package Game;

import Fight.Fights;
import Items.items;
import Locations.Forest;
import Locations.Shop;
import Story.City;
import Story.Intro;
import player.Inventory;
import player.Player;

import java.util.Scanner;

public class Main {

    public static Player player;

    public static void main(String[] args) {

       //region initialization
        Scanner input = new Scanner(System.in);
        Intro intro = new Intro();
        Forest forest = new Forest();
        //endregion

       //region Intro
        System.out.println(intro.getIntro());
        String name = input.nextLine();
        player = new Player(name, 90, 0, 1, 25);
        Inventory Inv = player.getInventory();
        Inv.addItem(items.POTIONS_SMALL, 10);
        //endregion

        forest.getForest();


    }
    public static Player getPlayer() {
        return player;
    }
}
