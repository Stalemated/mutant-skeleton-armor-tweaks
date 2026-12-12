package com.stalemated.mutantskeletweaks.config;

import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class MSATConfigScreen {
    private static final String TRANSLATION_PREFIX = "msat";

    private MSATConfigScreen() {
    }

    public static Screen create(Screen parent) {
        return builder(parent, MSATConfigRegistry.CONFIG).generateScreen();
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<MSATConfig> config) {
        return YaclScreenBuilder.create(parent, Component.translatable("msat.config_screen.title"), TRANSLATION_PREFIX)
                .category(config, "general", category -> category
                        .group("armor_effects", group -> group.include(
                                "enableSkullMultishot",
                                "enableChestplateDrawSpeed",
                                "enableChestplateCrossbowTweak",
                                "enableLeggingsEffect",
                                "enableBootsEffect")));
    }
}
