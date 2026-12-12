package com.stalemated.mutantskeletweaks.armor;

import fuzs.mutantmonsters.world.level.block.entity.SkullWithItemTagBlockEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.List;
import java.util.Optional;

public final class SkullBlockDrops {
    private static final String ITEM_TAG = "ItemTag";

    private SkullBlockDrops() {
    }

    public static void restoreItemTag(LootParams.Builder loot, List<ItemStack> drops) {
        itemTagOf(loot.getOptionalParameter(LootContextParams.BLOCK_ENTITY)).ifPresent(itemTag -> {
            for (ItemStack drop : drops) {
                if (MutantSkeletonArmor.isSkull(drop)) drop.getOrCreateTag().merge(itemTag);
            }
        });
    }

    private static Optional<CompoundTag> itemTagOf(BlockEntity blockEntity) {
        if (!(blockEntity instanceof SkullWithItemTagBlockEntity)) return Optional.empty();

        CompoundTag saved = blockEntity.saveWithoutMetadata();
        if (!saved.contains(ITEM_TAG, Tag.TAG_COMPOUND)) return Optional.empty();
        return Optional.of(saved.getCompound(ITEM_TAG));
    }
}
