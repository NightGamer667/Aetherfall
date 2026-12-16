package Fight;

import Parents.Entity;

public class Win {

    public Win(Entity en) {
        System.out.println("""
                Conrgratulation you won against %s
                """.formatted(en.getName()));

    }


}
