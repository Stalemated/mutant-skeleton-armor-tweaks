package com.stalemated.mutantskeletweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.stalemated.mutantskeletweaks.armor.ChestplateQuickCharge;
import com.stalemated.mutantskeletweaks.armor.SkullMultishot;
import fuzs.mutantmonsters.handler.PlayerEventsHandler;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerEventsHandler.class)
public abstract class PlayerEventsHandlerMixin {

    @WrapOperation(method = "onItemUseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;"))
    private static Item mutant_skeleton_armor_tweaks$toggleChestplateTweaks(ItemStack stack, Operation<Item> getItem, @Local(argsOnly = true) ItemStack useItem) {
        Item item = getItem.call(stack);
        if (stack != useItem) return item;
        return ChestplateQuickCharge.itemForBowCheck(useItem, item);
    }

    @ModifyExpressionValue(method = "onArrowLoose", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;getItemBySlot(Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;"))
    private static ItemStack mutant_skeleton_armor_tweaks$toggleSkullMultishot(ItemStack helmet) {
        return SkullMultishot.helmetSeenByMultishot(helmet);
    }
}
