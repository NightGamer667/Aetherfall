package player;

import Game.Main;
import Items.items;

import java.util.HashMap;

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

    public void printInventory() {
        StringBuilder stringBuilder = new StringBuilder();

        for (items items : inventory.keySet()){

            stringBuilder.append(items.name()).append(", ").append(inventory.get(items)).append("\n");

        }
        System.out.println(stringBuilder);
    }

}
