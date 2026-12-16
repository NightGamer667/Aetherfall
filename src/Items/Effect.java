package Items;

import Game.Main;
import Parents.ItemMaster;
import player.Inventory;
import player.Level;
import player.Player;

public class Effect extends ItemMaster {
    public Effect(items itemType) {
        super(itemType);
    }

    public void healEffect(Player player, items item, int amount){
        Inventory inv = player.getInventory();
        Level l = new Level();
        int level = player.getLevel();

        if (player.getInventory().getAmount(getItemType()) > 0) {
            inv.useItem(item, amount);
            player.setHP(Math.min(l.lvlthp(player), player.getHP() + getItemType().getStrength()));

        }

    }
}
