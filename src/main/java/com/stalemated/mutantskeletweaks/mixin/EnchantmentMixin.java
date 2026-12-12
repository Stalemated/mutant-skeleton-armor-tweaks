package com.stalemated.mutantskeletweaks.mixin;

import com.stalemated.mutantskeletweaks.helper.ArmorEnchantabilityHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Enchantment.class)
public abstract class EnchantmentMixin {
    @Final
    @Shadow
    public EnchantmentCategory category;

    @Inject(method = "canEnchant", at = @At("HEAD"), cancellable = true)
    private void mutant_skeleton_armor_tweaks$allowMutantSkullEnchantments(ItemStack itemStack, CallbackInfoReturnable<Boolean> cir) {
        ArmorEnchantabilityHelper.allowMutantSkullEnchantments(category, itemStack, cir);
    }
}
