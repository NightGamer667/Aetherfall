package player;

public class Level {



    public int lvlthp(Player player){

        int currenLevel = player.getLevel();
        return player.getMaxHP() + (currenLevel - 1) * 40;

    }


}



