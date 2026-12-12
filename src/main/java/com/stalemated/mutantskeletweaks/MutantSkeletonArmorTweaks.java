package com.stalemated.mutantskeletweaks;

import com.stalemated.mutantskeletweaks.config.MSATConfigRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? if fabric {
import net.fabricmc.api.ModInitializer;
//?} elif forge {
/*import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
*///?} elif neoforge {
/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
*///?}

//? if forge || neoforge {
/*@Mod(MutantSkeletonArmorTweaks.MOD_ID)
*///?}
public final class MutantSkeletonArmorTweaks //? if fabric
implements ModInitializer
{
    public static final String MOD_ID = "mutant_skeleton_armor_tweaks";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    //? if fabric {
    @Override
    public void onInitialize() {
        init();
    }
    //?} elif forge {
    /*public MutantSkeletonArmorTweaks() {
        init();
        if (FMLEnvironment.dist == Dist.CLIENT) MSATClient.init();
    }
    *///?} elif neoforge {
    /*public MutantSkeletonArmorTweaks(Dist dist) {
        init();
        if (dist == Dist.CLIENT) MSATClient.init();
    }
    *///?}

    private static void init() {
        MSATConfigRegistry.register();

        LOGGER.info("Mutant Skeleton Armor Tweaks loaded successfully!");
    }
}
