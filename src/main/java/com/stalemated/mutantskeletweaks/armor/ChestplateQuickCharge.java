package com.stalemated.mutantskeletweaks.armor;

import com.stalemated.mutantskeletweaks.config.MSATConfig;
import com.stalemated.mutantskeletweaks.config.MSATConfigRegistry;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ChestplateQuickCharge {
    private ChestplateQuickCharge() {
    }

    public static Item itemForBowCheck(ItemStack weapon, Item item) {
        MSATConfig config = MSATConfigRegistry.CONFIG.get();
        boolean chargesFaster = chargesFaster(item instanceof BowItem, CrossbowTweakWeapons.contains(weapon), config.enableChestplateDrawSpeed, config.enableChestplateCrossbowTweak);
        return chargesFaster ? Items.BOW : Items.AIR;
    }

    static boolean chargesFaster(boolean isBow, boolean isCrossbowLike, boolean drawSpeedEnabled, boolean crossbowTweakEnabled) {
        if (!drawSpeedEnabled) return false;
        return isBow || crossbowTweakEnabled && isCrossbowLike;
    }
}
