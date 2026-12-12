package com.stalemated.mutantskeletweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.stalemated.mutantskeletweaks.armor.SkullEnchanting;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(EnchantmentHelper.class)
public abstract class EnchantmentHelperMixin {

    @ModifyReturnValue(method = "getAvailableEnchantmentResults", at = @At("RETURN"))
    private static List<EnchantmentInstance> mutant_skeleton_armor_tweaks$addMutantSkullEnchantments(List<EnchantmentInstance> offered, int power, ItemStack itemStack, boolean treasureAllowed) {
        offered.addAll(SkullEnchanting.missingTableOffers(power, itemStack, treasureAllowed, offered));
        return offered;
    }
}
