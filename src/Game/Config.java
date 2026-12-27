package Game;

import Locations.MainMenu;

import java.time.LocalDateTime;


public class Config {

    public void getConfig() {
        MainMenu MainMenu = new MainMenu();
        System.out.println("In Maintenance");

        LocalDateTime time = LocalDateTime.now().plusSeconds(20);

        while (!LocalDateTime.now().isBefore(time)) {
            MainMenu.getMainMenu();
        }

    }



}
