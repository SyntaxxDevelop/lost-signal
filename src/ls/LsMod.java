package ls;

import ls.content.SicnorpPlanet;
import ls.content.SyntaxxTeam;
import mindustry.mod.Mod;

public class LsMod extends Mod{

    @Override
    public void loadContent(){
        // add your item and block loaders above these lines
        SyntaxxTeam.load();
        SicnorpPlanet.load();
    }
}
