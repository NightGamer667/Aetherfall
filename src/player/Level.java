package player;

import java.util.Random;

public class Level {



    public int lvlthp(Player player){
        for (int i = 1; player.getLevel() > i; i++ ){
            switch (i){

                case 1:
                    return (player.getHP() + 0);

                case 2:
                    return (player.getHP() + 30);

                case 3:
                    return (player.getHP() + 60);

                case 4:
                    return (player.getHP() + 120);

                case 5:
                    return (player.getHP() + 240);

            }
        }

        return 0;
    }


}



