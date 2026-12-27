package player;

public class Level {



    public int lvlthp(Player player){

        if (player.getLevel() >= 1){
            if(player.getLevel() == 1){
                return player.getMaxHP();
            }
            if(player.getLevel() == 2){
                return player.getMaxHP() + 35;
            }
            if(player.getLevel() == 3){
                return player.getMaxHP() + 70;
            }
            if(player.getLevel() == 4){
                return player.getMaxHP() + 140;
            }
            if(player.getLevel() == 5){
                return player.getMaxHP() + 280;
            }
        }


    }


}



