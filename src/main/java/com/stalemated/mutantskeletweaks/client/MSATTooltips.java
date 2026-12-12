package com.stalemated.mutantskeletweaks.client;

import com.stalemated.customtooltips.api.CustomTooltipApi;
import com.stalemated.customtooltips.api.enums.TooltipStyle;
import com.stalemated.mutantskeletweaks.armor.MutantSkeletonArmor;
import com.stalemated.mutantskeletweaks.config.MSATConfig;
import com.stalemated.mutantskeletweaks.config.MSATConfigRegistry;

import java.util.ArrayList;
import java.util.List;

public class MSATTooltips {

    public static void register() {
        CustomTooltipApi.builder(MutantSkeletonArmor.SKULL.toString())
                .id("mutant_skeleton_armor_tweaks:skull_multishot")
                .displayCondition(s -> MSATConfigRegistry.CONFIG.get().enableSkullMultishot)
                .addLine(CustomTooltipApi.translate("msat.tooltip.skull_multishot"))
                .style(TooltipStyle.SOLID)
                .colors("#FFD700")
                .requireKeybind(true)
                .register();

        CustomTooltipApi.builder(MutantSkeletonArmor.CHESTPLATE.toString())
                .id("mutant_skeleton_armor_tweaks:chestplate_draw_speed")
                .displayCondition(s -> MSATConfigRegistry.CONFIG.get().enableChestplateDrawSpeed)
                .dynamicText(s -> {
                    MSATConfig config = MSATConfigRegistry.CONFIG.get();
                    List<String> lines = new ArrayList<>();

                    lines.add(CustomTooltipApi.translate("msat.tooltip.chestplate_draw_speed.enabled"));

                    if (config.enableChestplateCrossbowTweak) {
                        lines.add(CustomTooltipApi.translate("msat.tooltip.chestplate_crossbow.enabled"));
                    } else {
                        lines.add(CustomTooltipApi.translate("msat.tooltip.chestplate_crossbow.disabled"));
                    }

                    return lines;
                })
                .style(TooltipStyle.SOLID)
                .requireKeybind(true)
                .register();

        CustomTooltipApi.builder(MutantSkeletonArmor.LEGGINGS.toString())
                .id("mutant_skeleton_armor_tweaks:leggings_speed")
                .displayCondition(s -> MSATConfigRegistry.CONFIG.get().enableLeggingsEffect)
                .addLine(CustomTooltipApi.translate("effect.minecraft.speed") + CustomTooltipApi.translate("msat.tooltip.speed"))
                .style(TooltipStyle.SOLID)
                .colors("#5541F8")
                .register();

        CustomTooltipApi.builder(MutantSkeletonArmor.BOOTS.toString())
                .id("mutant_skeleton_armor_tweaks:boots_jump_boost")
                .displayCondition(s -> MSATConfigRegistry.CONFIG.get().enableBootsEffect)
                .addLine(CustomTooltipApi.translate("effect.minecraft.jump_boost") + CustomTooltipApi.translate("msat.tooltip.jump_boost"))
                .style(TooltipStyle.SOLID)
                .colors("#5541F8")
                .register();
    }
}
