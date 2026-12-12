package com.stalemated.mutantskeletweaks.armor;

import com.stalemated.lib.util.ResourceIds;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class CrossbowTweakWeapons {
    private static final TagKey<Item> RANGED_WEAPONS = TagKey.create(Registries.ITEM, ResourceIds.of("c", "ranged_weapons"));

    private CrossbowTweakWeapons() {
    }

    public static boolean contains(ItemStack weapon) {
        return weapon.is(Items.CROSSBOW) || weapon.is(RANGED_WEAPONS);
    }
}
