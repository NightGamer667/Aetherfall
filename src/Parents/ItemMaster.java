package Parents;

import Items.items;

public class ItemMaster {

    private final items itemType;

    public ItemMaster(items itemType) {
        this.itemType = itemType;
    }






    public items getItemType() {
        return itemType;
    }

    public int getPotionStrength() {
        return itemType.getStrength();
    }

    public int getPrice() {
        return itemType.getPrice();
    }
}