package ls.content;

import arc.graphics.Color;
import arc.math.geom.Vec3;
import arc.util.noise.Simplex;
import mindustry.content.Blocks;
import mindustry.maps.planet.SerpuloPlanetGenerator;
import mindustry.type.Sector;
import mindustry.world.Tile;
import mindustry.world.blocks.environment.Prop;
import mindustry.world.blocks.environment.StaticWall;

public class SicnorpGenerator extends SerpuloPlanetGenerator{
    private final Color
        dim = Color.valueOf("8b919b"),
        metal = Color.valueOf("b9bec6"),
        bright = Color.valueOf("e1e4e8"),
        voidBlack = Color.valueOf("0c0c11");

    // colors of the globe
    @Override
    public void getColor(Vec3 p, Color out){
        if(Simplex.noise3d(seed + 9, 6, 0.6, 1.8, p.x, p.y, p.z) > 0.54f){
            out.set(voidBlack);
            return;
        }
        float n = Simplex.noise3d(seed + 3, 4, 0.5, 0.8, p.x, p.y, p.z);
        out.set(n < 0.45f ? dim : n < 0.55f ? metal : bright);
    }

    @Override
    public boolean isEmissive(){
        return false;
    }

    @Override
    public boolean allowLanding(Sector sector){
        return true;
    }

    // Serpulo builds the map, then we repaint it
    @Override
    protected void generate(){
        super.generate();

        for(Tile tile : tiles){
            boolean corrupted = noise(tile.x, tile.y, 5, 0.6, 40, 1) > 0.58f;

            // keep liquids, and floors you can mine such as sand
            if(!tile.floor().isLiquid && tile.floor().itemDrop == null){
                tile.setFloorUnder((corrupted ? Blocks.darkPanel3 : Blocks.metalFloor).asFloor());
            }

            if(tile.block() instanceof StaticWall){
                tile.setBlock(Blocks.darkMetal);
            }else if(tile.block() instanceof Prop){
                tile.setBlock(Blocks.air);
            }
        }
    }
}
