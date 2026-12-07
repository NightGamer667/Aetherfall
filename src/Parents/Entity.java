package Parents;

// Rekonstruiert anhand des Goblin-Konstruktors und der verwendeten Methoden.
public class Entity {

    private String Name;
    private int Livepoints;
    private int Mana;
    private int Level;

    public Entity(String Name, int Livepoints, int Mana, int Level) {
        this.Name = Name;
        this.Livepoints = Livepoints;
        this.Mana = Mana;
        this.Level = Level;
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

    public void setLivepoints(int Livepoints) {
        this.Livepoints = Livepoints;
    }

    public void setLevel(int Level) {
        this.Level = Level;
    }

    public void setMana(int Mana) {
        this.Mana = Mana;
    }
}
