package Items;

import Parents.ItemMaster;
import player.Player;

public class Potion extends ItemMaster {

    public Potion(items items) {
        super(items);
    }

    public void getUsed(Player player) {

        if (player.getInventory().getAmount(getItemType()) > 0) {

            player.setHP(Math.min(120, player.getHP() + getItemType().getStrength()));
            player.getInventory().removeItem(getItemType(), 1);

        }
    }
}