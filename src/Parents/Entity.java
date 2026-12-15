package Parents;


import player.Player;

public class Entity {

    private String Name;
    private int Livepoints;
    private int Mana;
    private int Level;
    private int Damage;


    public Entity(String Name, int Livepoints, int Mana, int Level, int Damage) {
        this.Name = Name;
        this.Livepoints = Livepoints;
        this.Mana = Mana;
        this.Level = Level;
        this.Damage = Damage;

    }

    public String getName() {
        return Name;
    }

    public int getLivepoints() {
        return Livepoints;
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

    public void setName(String name) {
        Name = name;
    }

    public void setDamage(int damage) { this.Damage = damage; }

    public void setLivepoints(int Livepoints) {
        this.Livepoints = Livepoints;
    }

    public void setLevel(int Level) {
        this.Level = Level;
    }

    public void checkPlayerLevel(Player p) {
        if (p.getLevel() >= 1) {
            setLevel(Math.max(0, p.getLevel() - 1));
        }
    }

    public void setMana(int Mana) {
        this.Mana = Mana;
    }


    public String getEntityStats() {
        return (Name + " (HP: " + Livepoints + ", Mana: " + Mana + ", Level: " + Level + ")");
    }


}
