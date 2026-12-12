package com.stalemated.mutantskeletweaks.armor;

import net.minecraft.world.item.enchantment.EnchantmentCategory;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SkullEnchantingTest {
    @Test
    void helmetAndGeneralArmorEnchantmentsApplyToTheSkull() {
        List<EnchantmentCategory> accepted = List.of(
                EnchantmentCategory.ARMOR,
                EnchantmentCategory.ARMOR_HEAD,
                EnchantmentCategory.BREAKABLE,
                EnchantmentCategory.VANISHABLE);

        assertEquals(accepted, accepted.stream().filter(SkullEnchanting::acceptsCategory).toList());
    }

    @Test
    void enchantmentsForOtherArmorPiecesAndToolsDoNotApplyToTheSkull() {
        List<EnchantmentCategory> rejected = List.of(
                EnchantmentCategory.ARMOR_CHEST,
                EnchantmentCategory.ARMOR_LEGS,
                EnchantmentCategory.ARMOR_FEET,
                EnchantmentCategory.WEAPON,
                EnchantmentCategory.DIGGER,
                EnchantmentCategory.BOW);

        assertEquals(List.of(), rejected.stream().filter(SkullEnchanting::acceptsCategory).toList());
    }
}
