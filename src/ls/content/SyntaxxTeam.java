package ls.content;

import arc.graphics.Color;
import mindustry.game.Team;

/** The Syntaxx: a corrupted automated immune system. */
public class SyntaxxTeam{
    public static final Color
        bone = Color.valueOf("ece8dc"),
        silver = Color.valueOf("9a9fa6"),
        teal = Color.valueOf("2fe6d0");

    public static Team team;

    public static void load(){
        // takes over one of the unused numbered team slots
        team = Team.get(42);
        team.name = "syntaxx";
        team.color.set(teal);

        Color[] colors = {bone, teal, silver};
        for(int i = 0; i < 3; i++){
            team.palette[i].set(colors[i]);
            team.palettei[i] = colors[i].rgba();
        }
    }
}
