package com.stalemated.mutantskeletweaks.armor;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InfusionModifiersTest {
    private static final UUID INFUSION_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private static final UUID ARMOR_ID = UUID.fromString("00000000-0000-0000-0000-000000000002");

    @Test
    void attackBonusWithTheSameIdIsAddedToTheExistingAmount() {
        Multimap<String, AttributeModifier> current = HashMultimap.create();
        current.put("attack_damage", new AttributeModifier(INFUSION_ID, "Weapon modifier", 2, Operation.ADDITION));

        Multimap<String, AttributeModifier> merged = InfusionModifiers.merge(
                current,
                List.of(new InfusionModifiers.Bonus<>("attack_damage", new AttributeModifier(INFUSION_ID, "Infusion modifier", 3, Operation.ADDITION))),
                "attack_damage"::equals);

        AttributeModifier damage = merged.get("attack_damage").iterator().next();
        assertEquals(1, merged.get("attack_damage").size());
        assertEquals(5, damage.getAmount());
        assertEquals("Weapon modifier", damage.getName());
    }

    @Test
    void bonusesForOtherAttributesAreAddedNextToTheCurrentModifiers() {
        Multimap<String, AttributeModifier> current = HashMultimap.create();
        current.put("armor", new AttributeModifier(ARMOR_ID, "Armor modifier", 3, Operation.ADDITION));

        Multimap<String, AttributeModifier> merged = InfusionModifiers.merge(
                current,
                List.of(new InfusionModifiers.Bonus<>("armor_toughness", new AttributeModifier(INFUSION_ID, "Infusion modifier", 1, Operation.ADDITION))),
                "attack_damage"::equals);

        assertEquals(List.of(ARMOR_ID), merged.get("armor").stream().map(AttributeModifier::getId).toList());
        assertEquals(List.of(INFUSION_ID), merged.get("armor_toughness").stream().map(AttributeModifier::getId).toList());
    }
}
