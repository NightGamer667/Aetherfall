package Fight;

import Parents.Entity;

public class Win {

    public Win(Entity en) {
        System.out.printf("""
                Conrgratulation you won against %s
                """, en.getName());

    }


}
