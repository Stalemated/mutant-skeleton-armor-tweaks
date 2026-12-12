package com.stalemated.mutantskeletweaks.config;

import com.stalemated.lib.config.SLibConfig;
import com.stalemated.lib.config.SyncedConfigManager;

import static com.stalemated.mutantskeletweaks.MutantSkeletonArmorTweaks.LOGGER;
import static com.stalemated.mutantskeletweaks.MutantSkeletonArmorTweaks.MOD_ID;

public final class MSATConfigRegistry {
    public static final SyncedConfigManager<MSATConfig> CONFIG = SLibConfig.synced(MOD_ID, MSATConfig.class)
            .logger(LOGGER)
            .build();

    private MSATConfigRegistry() {
    }

    public static void register() {
        CONFIG.register();
    }
}
