package Items;

import Parents.ItemMaster;
import player.Level;
import player.Player;

public class Potion extends ItemMaster {
    Level level;
    public Potion(items items) {
        super(items);
    }

    public void getUsed(Player player, items items) {

        if (player.getInventory().getAmount(items) > 0) {

            player.setHP(Math.min(level.lvlthp(player), player.getHP() + items.getStrength()));
            player.getInventory().removeItem(items, 1);

        }
    }
}