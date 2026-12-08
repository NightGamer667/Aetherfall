package player;

import Items.items;

import java.util.HashMap;

public class Inventory {

    private HashMap<items, Integer> items;

    public void addItem(items item, int amount) {
        items.put (item, amount);
    }
    public void removeItem(items item, int amount) {
        items.remove(item, amount);
    }
    public int getAmount(items item) {
        return items.getOrDefault(items, 0);
    }
    public boolean hasItem(items item, int amount) {
        return getAmount(item) > 0;
    }

    public void printInventory() {
        System.out.println(items);
    }

}
