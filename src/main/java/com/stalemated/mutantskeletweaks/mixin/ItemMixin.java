package com.stalemated.mutantskeletweaks.mixin;

import com.stalemated.mutantskeletweaks.armor.MutantSkeletonArmor;
import com.stalemated.mutantskeletweaks.armor.SkullEnchanting;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {

    @Inject(method = "isEnchantable", at = @At("HEAD"), cancellable = true)
    private void mutant_skeleton_armor_tweaks$forceSkullEnchantable(ItemStack itemStack, CallbackInfoReturnable<Boolean> cir) {
        if (MutantSkeletonArmor.isSkull((Item) (Object) this)) cir.setReturnValue(true);
    }

    @Inject(method = "getEnchantmentValue", at = @At("HEAD"), cancellable = true)
    private void mutant_skeleton_armor_tweaks$setSkullEnchantmentValue(CallbackInfoReturnable<Integer> cir) {
        if (MutantSkeletonArmor.isSkull((Item) (Object) this)) cir.setReturnValue(SkullEnchanting.ENCHANTMENT_VALUE);
    }
}
