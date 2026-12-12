package com.stalemated.mutantskeletweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.stalemated.mutantskeletweaks.armor.SkullBlockDrops;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(BlockBehaviour.class)
public abstract class BlockBehaviourMixin {

    @ModifyReturnValue(method = "getDrops(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/storage/loot/LootParams$Builder;)Ljava/util/List;", at = @At("RETURN"))
    private List<ItemStack> mutant_skeleton_armor_tweaks$restoreAllTagsToSkullDrop(List<ItemStack> drops, BlockState blockState, LootParams.Builder builder) {
        SkullBlockDrops.restoreItemTag(builder, drops);
        return drops;
    }
}
