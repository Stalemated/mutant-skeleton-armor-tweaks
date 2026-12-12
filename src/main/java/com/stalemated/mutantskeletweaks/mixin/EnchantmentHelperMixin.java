package com.stalemated.mutantskeletweaks.mixin;

import com.stalemated.mutantskeletweaks.helper.ArmorEnchantabilityHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(EnchantmentHelper.class)
public abstract class EnchantmentHelperMixin {

    @Inject(method = "getAvailableEnchantmentResults", at = @At("RETURN"))
    private static void mutant_skeleton_armor_tweaks$addMutantSkullEnchantments(int power, ItemStack itemStack, boolean treasureAllowed, CallbackInfoReturnable<List<EnchantmentInstance>> cir) {
        ArmorEnchantabilityHelper.addMutantSkullEnchantments(power, itemStack, treasureAllowed, cir.getReturnValue());
    }
}
