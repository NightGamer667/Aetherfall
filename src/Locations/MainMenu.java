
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
    File file = new File("Save");
    Intro intro = new Intro();
    Forest forest = new Forest();
    boolean firstTime = true;

    public void getMainMenu() {
        Scanner sc = new Scanner(System.in);


        System.out.println("Main Menu:");
        System.out.println();
        System.out.println("1. Start Game");
        System.out.println("2. Config");
        System.out.println("3. Quit Game");
        System.out.println();
        System.out.println("Enter your choice:");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:

                if(firstTime) {
                    System.out.println(intro.getIntro());
                    String name = sc.nextLine();

                    player = new Player(name, 90, 0, 1, 115);
                    player.setMaxHP(player.getHP());
                    player.setMaxDamage(player.getDamage());
                    player.setMaxMana(player.getMana());

                    Inventory inventory = player.getInventory();
                    inventory.addItem(items.POTIONS_SMALL, 10);
                    player.addMoney(1000);
                    firstTime = false;
                }


                forest.getForest(sc);

                try {
                    if (!file.exists()) {
                        file.createNewFile();
                        try (FileWriter writer = new FileWriter(file)) {
                            writer.write("Name: " + player.getName());
                            writer.write("\nHP: " + player.getHP());
                            writer.write("\nMana: " + player.getMana());
                            writer.write("\nLevel: " + player.getLevel());
                            writer.write("\nDamage: " + player.getDamage());
                        }
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                break;

            case 2:
                Config config = new Config();
                config.getConfig();
                break;

            case 3:
                System.out.println("ExitGame...");
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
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
