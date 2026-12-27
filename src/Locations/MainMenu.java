package Locations;

import Game.Config;
import Game.Exit;
import Items.items;
import Story.Intro;
import player.Inventory;
import player.Player;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class MainMenu {
    public static Player player;


    public void getMainMenu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Main Menu:");
        System.out.println(" ");
        System.out.println("1. Start Game");
        System.out.println("2. Config");
        System.out.println("3. Quit Game");
        System.out.println(" ");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        switch (choice) {
            //region case 1
            case 1:
                File file = new File("Save");


                //region initialization

                Scanner input = new Scanner(System.in);
                Intro intro = new Intro();
                Forest forest = new Forest();
                //endregion

                //region Intro
                System.out.println(intro.getIntro());
                String name = input.nextLine();
                player = new Player(name, 90, 0, 1, 115);
                Inventory Inv = player.getInventory();
                Inv.addItem(items.POTIONS_SMALL, 10);
                player.addMoney(1000);

                //endregion

                Inventory inv = player.getInventory();
                inv.printInventory();

                forest.getForest();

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


                break;
                //endregion


            case 2:
                Config config = new Config();
                config.getConfig();
            break;

            case 3:
                System.out.println("ExitGame...");
                new Exit(0);
                break;

            default:

                System.out.println("Wrong choice");

                getMainMenu();

                break;

        }

    }

    public static Player getPlayer() {
        return player;
    }


    }




