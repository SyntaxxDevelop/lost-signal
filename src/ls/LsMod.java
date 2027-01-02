package ls;

import ls.content.LsContent;
import ls.content.SicnorpPlanet;
import ls.content.SyntaxxTeam;
import mindustry.mod.Mod;

public class LsMod extends Mod{

    @Override
    public void loadContent(){
        // add your item and block loaders above these lines
        LsContent.load();
        SyntaxxTeam.load();
        SicnorpPlanet.load();
    }
}
