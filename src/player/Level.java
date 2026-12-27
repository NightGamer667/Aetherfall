package player;

public class Level {



    public int lvlthp(Player player){


            if(player.getLevel() == 1){
                return player.getMaxHP();
            }
            if(player.getLevel() == 2){
                return player.getMaxHP() + 50;
            }
            if(player.getLevel() == 3){
                return player.getMaxHP() + 80;
            }
            if(player.getLevel() == 4){
                return player.getMaxHP() + 120;
            }
            if(player.getLevel() == 5){
                return player.getMaxHP() + 170;
            }
            if(player.getLevel() == 6){
                return player.getMaxHP() + 200;
            }
            if(player.getLevel() == 7){
                return player.getMaxHP() + 230;
            }
            if(player.getLevel() == 8){
                return player.getMaxHP() + 280;
            }
            if(player.getLevel() == 9){
                return player.getMaxHP() + 310;
            }

        return 0;

    }


}



