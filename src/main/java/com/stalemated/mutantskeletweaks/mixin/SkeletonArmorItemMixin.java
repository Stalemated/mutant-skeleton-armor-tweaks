package com.stalemated.mutantskeletweaks.mixin;

import com.stalemated.mutantskeletweaks.handler.ArmorEffectsHandler;
import fuzs.mutantmonsters.world.item.SkeletonArmorItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(SkeletonArmorItem.class)
public abstract class SkeletonArmorItemMixin {

    @Redirect(method = "inventoryTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z"))
    private boolean mutant_skeleton_armor_tweaks$toggleArmorPotionEffects(Player player, MobEffectInstance effectInstance) {
        ArmorItem armorItem = (ArmorItem) (Object) this;
        ArmorItem.Type type = armorItem.getType();

        if (!ArmorEffectsHandler.shouldApplyEffect(type)) return false;

        return player.addEffect(effectInstance);
    }
}
