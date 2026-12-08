package Items;

import Locations.Places;
import player.Inventory;
import player.Player;

public class Potion {

    public void getUsed(Player player) {
        Inventory inventory = new Inventory();

        if(inventory.getAmount(items.POTIONS) > 0) {
            player.setHP(player.getHP() + 20);
        }
    }



}
