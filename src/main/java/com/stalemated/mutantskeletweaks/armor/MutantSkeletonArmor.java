package com.stalemated.mutantskeletweaks.armor;

import com.stalemated.lib.util.ResourceIds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class MutantSkeletonArmor {
    public static final ResourceLocation SKULL = mutantMonstersId("mutant_skeleton_skull");
    public static final ResourceLocation CHESTPLATE = mutantMonstersId("mutant_skeleton_chestplate");
    public static final ResourceLocation LEGGINGS = mutantMonstersId("mutant_skeleton_leggings");
    public static final ResourceLocation BOOTS = mutantMonstersId("mutant_skeleton_boots");

    private static volatile Item registeredSkull;

    private MutantSkeletonArmor() {
    }

    public static boolean isSkull(ItemStack stack) {
        return isSkull(stack.getItem());
    }

    public static boolean isSkull(Item item) {
        Item skull = registeredSkull();
        return skull != null && item == skull;
    }

    private static Item registeredSkull() {
        Item skull = registeredSkull;
        if (skull != null) return skull;
        skull = BuiltInRegistries.ITEM.getOptional(SKULL).orElse(null);
        registeredSkull = skull;
        return skull;
    }

    private static ResourceLocation mutantMonstersId(String path) {
        return ResourceIds.of("mutantmonsters", path);
    }
}
