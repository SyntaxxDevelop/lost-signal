package ls.content;

import arc.graphics.Color;
import mindustry.type.Item;
import mindustry.type.Liquid;
import mindustry.world.Block;
import mindustry.world.blocks.environment.Floor;
import mindustry.world.blocks.environment.OreBlock;
import mindustry.world.blocks.environment.StaticWall;
import mindustry.world.blocks.environment.TreeBlock;

public class LsContent{
    public static Item corrupt, fungus;
    public static Liquid corruptier;
    public static Block corruptTile, corruptPool, corruptWall, corruptTree, oreCorrupt, oreFungus;

    public static void load(){
        corrupt = new Item("corrupt", Color.valueOf("56347a")){{
            localizedName = "Corrupt";
            hardness = 2;
            alwaysUnlocked = true;
        }};

        fungus = new Item("fungus", Color.valueOf("70945f")){{
            localizedName = "Fungus";
            hardness = 1;
            flammability = 0.4f;
            alwaysUnlocked = true;
        }};

        corruptier = new Liquid("corruptier", Color.valueOf("1e182a")){{
            localizedName = "Corruptier";
            viscosity = 0.7f;
            alwaysUnlocked = true;
        }};

        corruptTile = new Floor("corrupt-tile"){{
            localizedName = "Corrupt Tile";
            variants = 3;
        }};

        corruptPool = new Floor("corrupt-pool"){{
            localizedName = "Corrupt Pool";
            variants = 0;
            isLiquid = true;
            liquidDrop = corruptier;
            speedMultiplier = 0.5f;
        }};

        corruptWall = new StaticWall("corrupt-wall"){{
            localizedName = "Corrupt Wall";
            variants = 2;
        }};

        corruptTree = new TreeBlock("corrupt-tree"){{
            localizedName = "Corrupt Tree";
        }};

        oreCorrupt = new OreBlock("ore-corrupt", corrupt);
        oreFungus = new OreBlock("ore-fungus", fungus);
    }
}
