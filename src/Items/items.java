package Items;

public enum items {

    POTIONS_SMALL("Small Potion", 20, 100, 25),
    POTIONS_MEDIUM("Potion",50, 200, 50),
    POTIONS_LARGE("High Potion",100, 400, 100),
    SWORD_BEGINNING("Tutorial Sword", 10, 10, 1);

    private final String name;
    private int strength;
    private final int price;
    private final int sellPrice;

    items(String name, int strength, int price,  int sellPrice) {
        this.name = name;
        this.strength = strength;
        this.price = price;
        this.sellPrice = sellPrice;
    }
    public String getName() {
        return name;
    }

    public int getStrength() {
        return strength;
    }
    public int getPrice() {
        return price;
    }
    public int getSellPrice() {
        return sellPrice;
    }

    public void setStrenght(int s){

        this.strength = s;
    }
    public void addStrenght(int s){
        int newStrength = strength + s;
        this.strength = newStrength;
    }
    

}