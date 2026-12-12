package com.stalemated.mutantskeletweaks.handler;

import com.stalemated.mutantskeletweaks.armor.MutantSkeletonArmor;
import fuzs.mutantmonsters.world.level.block.entity.SkullWithItemTagBlockEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.List;

public class SkullDropHandler {
    
    public static void processSkullDrop(LootParams.Builder builder, List<ItemStack> drops) {
        BlockEntity be = builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY);

        if (be instanceof SkullWithItemTagBlockEntity) {
            CompoundTag blockEntityNbt = be.saveWithoutMetadata();

            if (blockEntityNbt.contains("ItemTag", 10)) {
                putNbtOnDrop(blockEntityNbt, drops);
            }
        }
    }

    private static void putNbtOnDrop(CompoundTag compoundTag, List<ItemStack> drops) {
        CompoundTag itemTag = compoundTag.getCompound("ItemTag");

        for (ItemStack drop : drops) {
            if (MutantSkeletonArmor.isSkull(drop)) {
                drop.getOrCreateTag().merge(itemTag);
            }
        }
    }
}
