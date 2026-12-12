package com.stalemated.mutantskeletweaks.armor;

import com.stalemated.mutantskeletweaks.config.MSATConfig;
import com.stalemated.mutantskeletweaks.config.MSATConfigRegistry;
import net.minecraft.world.item.ArmorItem;

public final class ArmorPieceEffects {
    private ArmorPieceEffects() {
    }

    public static boolean isEnabled(ArmorItem.Type piece) {
        return isEnabled(piece, MSATConfigRegistry.CONFIG.get());
    }

    static boolean isEnabled(ArmorItem.Type piece, MSATConfig config) {
        return switch (piece) {
            case LEGGINGS -> config.enableLeggingsEffect;
            case BOOTS -> config.enableBootsEffect;
            default -> true;
        };
    }
}
