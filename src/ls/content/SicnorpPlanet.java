package ls.content;

import arc.graphics.Color;
import arc.math.Mathf;
import arc.math.Rand;
import arc.math.geom.Mat3D;
import arc.math.geom.Vec3;
import arc.struct.Seq;
import mindustry.content.Blocks;
import mindustry.content.Planets;
import mindustry.graphics.g3d.GenericMesh;
import mindustry.graphics.g3d.HexMesh;
import mindustry.graphics.g3d.HexSkyMesh;
import mindustry.graphics.g3d.MatMesh;
import mindustry.graphics.g3d.MultiMesh;
import mindustry.graphics.g3d.NoiseMesh;
import mindustry.type.Planet;

public class SicnorpPlanet{
    public static Planet sicnorp;

    public static void load(){
        sicnorp = new Planet("sicnorp", Planets.sun, 1f, 3){{
            localizedName = "S1cn0rp";
            description = "ERR: UNINDEXED FILE. Silver crust overrun by black corruption.";

            generator = new SicnorpGenerator();

            meshLoader = () -> {
                Seq<GenericMesh> meshes = new Seq<>(GenericMesh.class);
                meshes.add(new HexMesh(this, 6));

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

            cloudMeshLoader = () -> new MultiMesh(
                new HexSkyMesh(this, 13, 1.8f, 0.13f, 5, Color.valueOf("0a0a0eaa"), 2, 0.45f, 0.9f, 0.45f),
                new HexSkyMesh(this, 99, -2.4f, 0.17f, 5, Color.valueOf("d9dde280"), 2, 0.45f, 1.3f, 0.48f)
            );

            atmosphereColor = Color.valueOf("8d939e");
            atmosphereRadIn = 0.02f;
            atmosphereRadOut = 0.25f;
            landCloudColor = Color.valueOf("2a2b33");
            iconColor = Color.valueOf("c5cbd3");

            alwaysUnlocked = true;
            startSector = 15;
            defaultCore = Blocks.coreShard;
            allowWaves = true;
            allowLaunchSchematics = true;
            allowLaunchLoadout = true;

            ruleSetter = r -> r.waveTeam = SyntaxxTeam.team;
        }};
    }
}
