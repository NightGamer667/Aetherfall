package player;

import Game.Main;
import Items.items;

import java.util.HashMap;
import java.util.Scanner;

public class Inventory {

    private HashMap<items, Integer> inventory = new HashMap<>();

    public void addItem(items item, int amount) {
        int current = getAmount(item);
        if (amount > 0){
            int newammount = current + amount;
            inventory.put(item, newammount);
        }

    }

    public int getAmount(items item) {
        return inventory.getOrDefault(item, 0);
    }

    public void useItem(items item, int amount){

        int currentAmount = getAmount(item);
        int sum = currentAmount - amount;

        if (amount >= 0) {

            if (sum <= 0) {
                System.out.println("Not enough from " + item.name());
            }

            if (sum > 0) {
                inventory.remove(item);
                inventory.put(item, sum);
            }
            if (sum == 0) {
                inventory.remove(item);
            }
        }
    }

    public void removeItem(items item, int amount) {

        int currentAmount = getAmount(item);

        if (currentAmount >= amount && amount > 0 ){
            int newAmount = currentAmount - amount;

            if (newAmount == 0){
                inventory.remove(item);
            }else{
                inventory.put(item, newAmount);
            }
        }

    }



    public boolean hasItem(items item) {
        return getAmount(item) > 0;
    }

    public void printInventory(Scanner scan) {
        StringBuilder stringBuilder = new StringBuilder();
        System.out.println("""
                Item:    Amount:
                """);
        int i = 0;

        for (items items : inventory.keySet()){
            i++;


            stringBuilder.append(i).append(". ").append(items.getName()).append(", ").append(inventory.get(items)).append("\n");

        }

        System.out.println(stringBuilder);


    }



}
