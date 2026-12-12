package com.stalemated.mutantskeletweaks.armor;

import com.stalemated.mutantskeletweaks.config.MSATConfigRegistry;
import net.minecraft.world.item.ItemStack;

public final class SkullMultishot {
    private SkullMultishot() {
    }

    public static ItemStack helmetSeenByMultishot(ItemStack helmet) {
        if (!MSATConfigRegistry.CONFIG.get().enableSkullMultishot && MutantSkeletonArmor.isSkull(helmet)) return ItemStack.EMPTY;
        return helmet;
    }
}
