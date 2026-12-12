package com.stalemated.mutantskeletweaks.armor;

import com.stalemated.lib.util.ResourceIds;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public final class CrossbowTweakWeapons {
    private static final List<TagKey<Item>> RANGED_WEAPON_TAGS = List.of(
            itemTag("c", "ranged_weapons"),
            itemTag("forge", "tools/bows"),
            itemTag("forge", "tools/crossbows"));

    private CrossbowTweakWeapons() {
    }

    public static boolean contains(ItemStack weapon) {
        return weapon.is(Items.CROSSBOW) || RANGED_WEAPON_TAGS.stream().anyMatch(weapon::is);
    }

    private static TagKey<Item> itemTag(String namespace, String path) {
        return TagKey.create(Registries.ITEM, ResourceIds.of(namespace, path));
    }
}
