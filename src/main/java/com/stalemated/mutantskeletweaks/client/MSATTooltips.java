package com.stalemated.mutantskeletweaks.client;

import com.stalemated.customtooltips.api.CustomTooltipApi;
import com.stalemated.customtooltips.api.enums.TooltipStyle;
import com.stalemated.mutantskeletweaks.armor.MutantSkeletonArmor;
import com.stalemated.mutantskeletweaks.config.MSATConfigRegistry;

import java.util.List;

import static com.stalemated.customtooltips.api.CustomTooltipApi.translate;
import static com.stalemated.mutantskeletweaks.MutantSkeletonArmorTweaks.MOD_ID;

public final class MSATTooltips {
    private static final String SKULL_COLOR = "#FFD700";
    private static final String EFFECT_COLOR = "#5541F8";

    private MSATTooltips() {
    }

    public static void register() {
        CustomTooltipApi.builder(MutantSkeletonArmor.SKULL.toString())
                .id(entryId("skull_multishot"))
                .displayCondition(s -> MSATConfigRegistry.CONFIG.get().enableSkullMultishot)
                .addLine(translate("msat.tooltip.skull_multishot"))
                .style(TooltipStyle.SOLID)
                .colors(SKULL_COLOR)
                .requireKeybind(true)
                .register();

        CustomTooltipApi.builder(MutantSkeletonArmor.CHESTPLATE.toString())
                .id(entryId("chestplate_draw_speed"))
                .displayCondition(s -> MSATConfigRegistry.CONFIG.get().enableChestplateDrawSpeed)
                .dynamicText(s -> chestplateLines())
                .style(TooltipStyle.SOLID)
                .requireKeybind(true)
                .register();

        CustomTooltipApi.builder(MutantSkeletonArmor.LEGGINGS.toString())
                .id(entryId("leggings_speed"))
                .displayCondition(s -> MSATConfigRegistry.CONFIG.get().enableLeggingsEffect)
                .addLine(translate("effect.minecraft.speed") + translate("msat.tooltip.speed"))
                .style(TooltipStyle.SOLID)
                .colors(EFFECT_COLOR)
                .register();

        CustomTooltipApi.builder(MutantSkeletonArmor.BOOTS.toString())
                .id(entryId("boots_jump_boost"))
                .displayCondition(s -> MSATConfigRegistry.CONFIG.get().enableBootsEffect)
                .addLine(translate("effect.minecraft.jump_boost") + translate("msat.tooltip.jump_boost"))
                .style(TooltipStyle.SOLID)
                .colors(EFFECT_COLOR)
                .register();
    }

    private static List<String> chestplateLines() {
        String crossbowLine = MSATConfigRegistry.CONFIG.get().enableChestplateCrossbowTweak
                ? "msat.tooltip.chestplate_crossbow.enabled"
                : "msat.tooltip.chestplate_crossbow.disabled";
        return List.of(translate("msat.tooltip.chestplate_draw_speed.enabled"), translate(crossbowLine));
    }

    private static String entryId(String name) {
        return MOD_ID + ":" + name;
    }
}
