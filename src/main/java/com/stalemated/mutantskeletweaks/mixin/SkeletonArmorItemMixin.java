package com.stalemated.mutantskeletweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.stalemated.mutantskeletweaks.armor.ArmorPieceEffects;
import fuzs.mutantmonsters.world.item.SkeletonArmorItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SkeletonArmorItem.class)
public abstract class SkeletonArmorItemMixin {

    @WrapOperation(method = "inventoryTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z"))
    private boolean mutant_skeleton_armor_tweaks$toggleArmorPotionEffects(Player player, MobEffectInstance effectInstance, Operation<Boolean> addEffect) {
        if (!ArmorPieceEffects.isEnabled(((ArmorItem) (Object) this).getType())) return false;
        return addEffect.call(player, effectInstance);
    }
}
