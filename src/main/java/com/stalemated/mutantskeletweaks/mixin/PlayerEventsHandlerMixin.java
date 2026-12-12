package com.stalemated.mutantskeletweaks.mixin;

import com.stalemated.mutantskeletweaks.handler.ArmorEffectsHandler;
import fuzs.mutantmonsters.handler.PlayerEventsHandler;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(PlayerEventsHandler.class)
public abstract class PlayerEventsHandlerMixin {

    @Redirect(method = "onItemUseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;", ordinal = 1))
    private static Item mutant_skeleton_armor_tweaks$toggleChestplateTweaks(ItemStack instance) {
        return ArmorEffectsHandler.getDrawSpeedItem(instance);
    }

    @Redirect(method = "onArrowLoose", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;getItemBySlot(Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;"))
    private static ItemStack mutant_skeleton_armor_tweaks$toggleSkullMultishot(Player player, EquipmentSlot equipmentSlot) {
        return ArmorEffectsHandler.getSkullStack(player);
    }
}
