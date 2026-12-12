package com.stalemated.mutantskeletweaks;

import com.stalemated.lib.client.SLibConfigScreens;
import com.stalemated.lib.helper.PlatformHelper;
import com.stalemated.mutantskeletweaks.client.MSATTooltips;
import com.stalemated.mutantskeletweaks.config.MSATConfigScreen;

//? if fabric
import net.fabricmc.api.ClientModInitializer;

public final class MSATClient //? if fabric
implements ClientModInitializer
{
    //? if fabric {
    @Override
    public void onInitializeClient() {
        init();
    }
    //?} else {
    /*private MSATClient() {
    }
    *///?}

    static void init() {
        SLibConfigScreens.register(MutantSkeletonArmorTweaks.MOD_ID, () -> MSATConfigScreen::create);
        if (PlatformHelper.isModLoaded("customtooltips")) MSATTooltips.register();
    }
}
