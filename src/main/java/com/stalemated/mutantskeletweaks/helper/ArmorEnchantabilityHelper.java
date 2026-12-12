package com.stalemated.mutantskeletweaks.helper;

import com.stalemated.mutantskeletweaks.armor.MutantSkeletonArmor;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

public class ArmorEnchantabilityHelper {

    public static boolean enchantabilityConditions(EnchantmentCategory target, Item item) {
        if (!MutantSkeletonArmor.isSkull(item)) return false;

        return target == EnchantmentCategory.ARMOR ||
                target == EnchantmentCategory.ARMOR_HEAD ||
                target == EnchantmentCategory.BREAKABLE ||
                target == EnchantmentCategory.VANISHABLE;
    }

    public static void allowMutantSkullEnchantments(EnchantmentCategory target, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (enchantabilityConditions(target, stack.getItem())) {
            cir.setReturnValue(true);
        }
    }

    public static void addMutantSkullEnchantments(int power, ItemStack stack, boolean treasureAllowed, List<EnchantmentInstance> entries) {
        if (entries == null) return;

        for (Enchantment enchantment : BuiltInRegistries.ENCHANTMENT) {
            if (shouldAddEnchantment(enchantment, stack, treasureAllowed, entries)) {
                addEnchantmentLevels(entries, enchantment, power);
            }
        }
    }

    private static boolean shouldAddEnchantment(Enchantment enchantment, ItemStack stack, boolean treasureAllowed, List<EnchantmentInstance> entries) {
        if (enchantment.isTreasureOnly() && !treasureAllowed) return false;
        if (!enchantment.isDiscoverable()) return false;
        if (!enchantabilityConditions(enchantment.category, stack.getItem())) return false;

        for (EnchantmentInstance entry : entries) {
            if (entry.enchantment == enchantment) {
                return false;
            }
        }

        return true;
    }

    private static void addEnchantmentLevels(List<EnchantmentInstance> entries, Enchantment enchantment, int power) {
        for (int i = enchantment.getMaxLevel(); i >= enchantment.getMinLevel(); --i) {
            if (power >= enchantment.getMinCost(i) && power <= enchantment.getMaxCost(i)) {
                entries.add(new EnchantmentInstance(enchantment, i));
                break;
            }
        }
    }
}
