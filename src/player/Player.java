package player;

public class Player {

    private final Inventory inventory = new Inventory();
    String Name;
    int HP;
    int Mana;
    int Level;
    int Damage;
    int Money;
    int maxHP;
    int maxMana;
    int maxLevel;
    int maxDamage;

    public Player(String Name, int HP, int Mana, int Level, int damage) {
        this.Name = Name;
        this.HP = HP;
        this.Mana = Mana;
        this.Level = Level;
        this.Damage = damage;
    }

    public Inventory getInventory() {
        return inventory;
    }
    public String getName() {
        return Name;
    }
    public int getHP() {
        return HP;
    }
    public int getMana() {
        return Mana;
    }
    public int getLevel() {
        return Level;
    }
    public int getDamage() {
        return Damage;
    }
    public int getMoney() {
        return Money;
    }
    public String getMoneyString() {
        return "Du Hast " + Money + "g";
    }
    public int getMaxHP() {
        return maxHP;
    }
    public int getMaxMana() {
        return maxMana;
    }
    public int getMaxLevel() {
        return maxLevel;
    }
    public int getMaxDamage() {
        return maxDamage;
    }



    public void setName(String name) {
        Name = name;
    }
    public void setMana(int mana) {
        Mana = mana;
    }
    public void setLevel(int level) {
        Level = level;
    }
    public void setHP(int HP) {
        this.HP = HP;
    }
    public void setDamage(int damage) {
        Damage = damage;
    }
    public void setMoney(int money) {
        Money = money;
    }
    public void setMaxHP(int maxHP) {
        this.maxHP = maxHP;
    }
    public void setMaxMana(int maxMana) {
        this.maxMana = maxMana;

    }
    public void setMaxLevel(int maxLevel) {
        this.maxLevel = maxLevel;
    }
    public void setMaxDamage(int maxDamage) {
        this.maxDamage = maxDamage;
    }




    public void addMoney(int money){
        int newMoney = getMoney() + money;
        setMoney(newMoney);
    }



    public String getPlayerStats() {
        return Name + " (HP: " + HP + ", Mana: " + Mana + ", Level: " + Level + ")";
    }
}
