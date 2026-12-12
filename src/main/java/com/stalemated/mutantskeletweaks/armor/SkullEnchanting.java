package com.stalemated.mutantskeletweaks.armor;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.EnchantmentInstance;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class SkullEnchanting {
    public static final int ENCHANTMENT_VALUE = 9;

    private static final Set<EnchantmentCategory> SKULL_CATEGORIES = Set.of(
            EnchantmentCategory.ARMOR,
            EnchantmentCategory.ARMOR_HEAD,
            EnchantmentCategory.BREAKABLE,
            EnchantmentCategory.VANISHABLE);

    private SkullEnchanting() {
    }

    public static boolean acceptsCategory(EnchantmentCategory category) {
        return SKULL_CATEGORIES.contains(category);
    }

    public static boolean canEnchant(ItemStack stack, EnchantmentCategory category) {
        return acceptsCategory(category) && MutantSkeletonArmor.isSkull(stack);
    }

    public static List<EnchantmentInstance> missingTableOffers(int power, ItemStack stack, boolean treasureAllowed, List<EnchantmentInstance> offered) {
        if (!MutantSkeletonArmor.isSkull(stack)) return List.of();

        List<EnchantmentInstance> missing = new ArrayList<>();
        for (Enchantment enchantment : BuiltInRegistries.ENCHANTMENT) {
            if (!isOfferable(enchantment, treasureAllowed) || isOffered(enchantment, offered)) continue;
            offerForPower(enchantment, power).ifPresent(missing::add);
        }
        return missing;
    }

    private static boolean isOfferable(Enchantment enchantment, boolean treasureAllowed) {
        if (enchantment.isTreasureOnly() && !treasureAllowed) return false;
        return enchantment.isDiscoverable() && acceptsCategory(enchantment.category);
    }

    private static boolean isOffered(Enchantment enchantment, List<EnchantmentInstance> offered) {
        return offered.stream().anyMatch(offer -> offer.enchantment == enchantment);
    }

    private static Optional<EnchantmentInstance> offerForPower(Enchantment enchantment, int power) {
        for (int level = enchantment.getMaxLevel(); level >= enchantment.getMinLevel(); level--) {
            if (power >= enchantment.getMinCost(level) && power <= enchantment.getMaxCost(level)) return Optional.of(new EnchantmentInstance(enchantment, level));
        }
        return Optional.empty();
    }
}
