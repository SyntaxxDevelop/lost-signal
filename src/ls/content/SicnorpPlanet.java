package ls.content;

import arc.graphics.Color;
import arc.math.Mathf;
import arc.math.geom.Vec3;
import mindustry.content.Planets;
import mindustry.graphics.Shaders;
import mindustry.graphics.g3d.HexMesh;
import mindustry.graphics.g3d.HexSkyMesh;
import mindustry.graphics.g3d.MultiMesh;
import mindustry.graphics.g3d.HexMesher;
import mindustry.type.Planet;

public class SicnorpPlanet{
    public static Planet sicnorp;

    static final Color[] glitch = {
        Color.valueOf("050507"), Color.valueOf("050507"),
        Color.valueOf("1a1c22"), Color.valueOf("ff00cc"),
        Color.valueOf("2fe6d0"), Color.valueOf("ece8dc")
    };

    // same spot on the globe always gives the same "random" number
    static float corrupt(Vec3 p){
        long key = (long)Mathf.floor(p.x * 7f) * 73856093L
            ^ (long)Mathf.floor(p.y * 7f) * 19349663L
            ^ (long)Mathf.floor(p.z * 7f) * 83492791L;
        return Mathf.randomSeed(key);
    }

    public static void load(){
        sicnorp = new Planet("sicnorp", Planets.sun, 1f){{
            localizedName = "S1cn0rp";
            description = "ERR: UNINDEXED FILE. Sector data corrupted. Do not load.";

            meshLoader = () -> new HexMesh(this, new HexMesher(){
                @Override
                public float getHeight(Vec3 position){
                    float n = corrupt(position);
                    return n > 0.93f ? 0.18f : n < 0.07f ? -0.15f : 0f;
                }

                @Override
                public void getColor(Vec3 position, Color out){
                    out.set(glitch[(int)(corrupt(position) * 997) % glitch.length]);
                }
            }, 5, Shaders.planet);
          cloudMeshLoader = () -> new MultiMesh(
    new HexSkyMesh(this, 13, 0.6f, 0.14f, 5, Color.valueOf("ff00cc80"), 2, 0.45f, 0.9f, 0.45f),
    new HexSkyMesh(this, 99, -0.9f, 0.18f, 5, Color.valueOf("2fe6d060"), 2, 0.45f, 1.4f, 0.5f)
);
            atmosphereColor = Color.valueOf("ff00cc");
            iconColor = Color.valueOf("ff00cc");
            accessible = false;
            alwaysUnlocked = true;
        }};
    }
}
