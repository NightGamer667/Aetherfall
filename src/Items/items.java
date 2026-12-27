package Items;

public enum items {

    POTIONS_SMALL("Small-Potion", 20, 100),
    POTIONS_MEDIUM("Potion",50, 200),
    POTIONS_LARGE("High-Potion",100, 400);

    private String name;
    private int strength;
    private final int price;

    items(String name, int strength, int price) {
        this.name = name;
        this.strength = strength;
        this.price = price;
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

    public void setStrenght(int s){
        this.strength = s;
    }


}