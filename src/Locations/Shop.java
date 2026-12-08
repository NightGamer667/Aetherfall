package Locations;

import Items.Potion;
import Items.items;
import Parents.ItemMaster;

public class Shop {

    public void getShop() {

        ItemMaster potionsmall = new Potion(items.POTIONS_SMALL);

        System.out.printf("""
                Shop:
                
                What do you want to do?
                
                Buy Potion Small for %dGold
                
                
                """, potionsmall.getPrice());


    }

}
