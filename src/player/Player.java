package player;

public class Player {

    private final Inventory inventory = new Inventory();
    String Name;
    int HP;
    int Mana;
    int Level;

    public Player(String Name, int HP, int Mana, int Level) {
        this.Name = Name;
        this.HP = HP;
        this.Mana = Mana;
        this.Level = Level;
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


    public String getPlayerStats() {
        return Name + " (HP: " + HP + ", Mana: " + Mana + ", Level: " + Level + ")";
    }
}
