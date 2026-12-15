package Game;

import Fight.Fights;
import Items.items;
import Locations.Forest;
import Locations.Shop;
import Story.City;
import Story.Intro;
import com.sun.java.accessibility.util.GUIInitializedListener;
import com.sun.security.auth.login.ConfigFile;
import player.Inventory;
import player.Player;

import java.io.*;
import java.util.Scanner;

public class Main {

    public static Player player;


    public static void main(String[] args) {
        File file = new File("Save");


        //region initialization
        Scanner input = new Scanner(System.in);
        Intro intro = new Intro();
        Forest forest = new Forest();
        //endregion

        //region Intro
        System.out.println(intro.getIntro());
        String name = input.nextLine();
        player = new Player(name, 90, 0, 1, 15);
        Inventory Inv = player.getInventory();
        Inv.addItem(items.POTIONS_SMALL, 10);
        player.addMoney(1000);



        //endregion

        Inventory inv = player.getInventory();
        inv.printInventory();

        try {

            if(!file.exists() ){
                file.createNewFile();
                FileWriter writer = new FileWriter(file);
                writer.write("Name: " + player.getName());
                writer.write("\nHP: " + player.getHP());
                writer.write("\nMana: " + player.getMana());
                writer.write("\nLevel: " + player.getLevel());
                writer.write("\nDamage: " + player.getDamage());
                writer.close();
            }



        } catch (IOException e) {
            throw new RuntimeException(e);
        }





        forest.getForest();


    }
    public static Player getPlayer() {
        return player;
    }
}
