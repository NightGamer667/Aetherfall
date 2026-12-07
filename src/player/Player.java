package player;

public class Player {

    String Name;
    int Livepoints;
    int Mana;
    int Level;

    public Player(String Name, int Livepoints, int Mana, int Level) {
        this.Name = Name;
        this.Livepoints = Livepoints;
        this.Mana = Mana;
        this.Level = Level;
    }

    public Player() {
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

    // Rekonstruiert: Die Main benutzt diese Methode bereits.
    public void setLivepoints(int Livepoints) {
        this.Livepoints = Livepoints;
    }

    // Rekonstruiert: Das ursprüngliche Ausgabeformat ist unbekannt.
    public String getPlayerStats() {
        return Name + " (HP: " + Livepoints + ", Mana: " + Mana + ", Level: " + Level + ")";
    }
}
