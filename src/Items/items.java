package Items;

public enum items {

    POTIONS_SMALL(20, 100),
    POTIONS_MEDIUM(50, 200),
    POTIONS_LARGE(100, 400);

    private int strength;
    private final int price;

    items(int strength, int price) {
        this.strength = strength;
        this.price = price;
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