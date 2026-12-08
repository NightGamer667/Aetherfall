package player;

import Items.items;

import java.util.HashMap;

public class Inventory {

    private HashMap<items, Integer> inventory = new HashMap<>();

    public void addItem(items item, int amount) {
        inventory.put (item, amount);
    }
    public void removeItem(items item, int amount) {
        inventory.remove(item, amount);
    }
    public int getAmount(items item) {
        return inventory.getOrDefault(item, 0);
    }
    public boolean hasItem(items item) {
        return getAmount(item) > 0;
    }

    public void printInventory() {
        System.out.println(inventory);
    }

}
