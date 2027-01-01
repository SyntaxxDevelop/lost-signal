package ls.content;

import arc.graphics.Color;
import arc.math.Mathf;
import arc.math.Rand;
import arc.math.geom.Mat3D;
import arc.math.geom.Vec3;
import arc.struct.Seq;
import arc.util.noise.Simplex;
import mindustry.content.Blocks;
import mindustry.content.Planets;
import mindustry.graphics.g3d.GenericMesh;
import mindustry.graphics.g3d.HexMesh;
import mindustry.graphics.g3d.HexSkyMesh;
import mindustry.graphics.g3d.MatMesh;
import mindustry.graphics.g3d.MultiMesh;
import mindustry.graphics.g3d.NoiseMesh;
import mindustry.maps.planet.SerpuloPlanetGenerator;
import mindustry.type.Planet;
import mindustry.type.Sector;

public class SicnorpPlanet{
    public static Planet sicnorp;

    public static void load(){
        sicnorp = new Planet("sicnorp", Planets.sun, 1f, 3){{
            localizedName = "S1cn0rp";
            alwaysUnlocked = true;
            accessible = true;
            defaultCore = Blocks.coreShard;
            iconColor = Color.valueOf("c5cbd3");
            atmosphereColor = Color.valueOf("8d939e");

            generator = new SerpuloPlanetGenerator(){
                @Override
                public boolean allowLanding(Sector sector){
                    return true;
                }

                @Override
                public void getColor(Vec3 p, Color out){
                    super.getColor(p, out);
                    float light = 0.45f + 0.55f * (out.r + out.g + out.b) / 3f;
                    out.set(light, light * 1.02f, light * 1.06f, 1f);

                    // black corruption
                    if(Simplex.noise3d(9, 6, 0.6, 1.8, p.x, p.y, p.z) > 0.52f){
                        out.set(0.04f, 0.04f, 0.06f, 1f);
                    }
                }
            };

            meshLoader = () -> {
                Seq<GenericMesh> meshes = new Seq<>(GenericMesh.class);
                meshes.add(new HexMesh(this, 5));

                // debris ring
                Rand rand = new Rand(7);
                for(int i = 0; i < 90; i++){
                    float angle = i * 4f + rand.random(4f);
                    float dist = rand.random(1.45f, 1.75f);
                    Vec3 pos = new Vec3(Mathf.cosDeg(angle) * dist, rand.range(0.03f), Mathf.sinDeg(angle) * dist);
                    Color color = Color.valueOf(rand.chance(0.5) ? "b9bec6" : "15161b");

                    meshes.add(new MatMesh(
                        new NoiseMesh(this, i, 1, 0.02f + rand.random(0.035f), 2, 0.6f, 0.38f, 20f,
                            color, color, 1, 0.5f, 1f, 0.5f),
                        new Mat3D().setToTranslation(pos)));
                }
                return new MultiMesh(meshes.toArray());
            };

            // fast clouds
            cloudMeshLoader = () -> new MultiMesh(
                new HexSkyMesh(this, 13, 1.8f, 0.13f, 5, Color.valueOf("0a0a0eaa"), 2, 0.45f, 0.9f, 0.45f),
                new HexSkyMesh(this, 99, -2.4f, 0.17f, 5, Color.valueOf("d9dde280"), 2, 0.45f, 1.3f, 0.48f)
            );

            ruleSetter = r -> r.waveTeam = SyntaxxTeam.team;
        }};
    }
}
