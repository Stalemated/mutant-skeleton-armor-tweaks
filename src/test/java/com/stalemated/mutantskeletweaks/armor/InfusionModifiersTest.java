package com.stalemated.mutantskeletweaks.armor;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.EquipmentSlot;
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
    void anInfusionReplacesEveryModifierOfThePreviousInfusion() {
        Multimap<String, AttributeModifier> current = HashMultimap.create();
        current.put("armor", new AttributeModifier(ARMOR_ID, "Armor modifier", 3, Operation.ADDITION));
        current.put("armor", new AttributeModifier(INFUSION_ID, "Infusion modifier", 2, Operation.ADDITION));
        current.put("attack_damage", new AttributeModifier(INFUSION_ID, "Infusion modifier", 1, Operation.ADDITION));

        Multimap<String, AttributeModifier> merged = InfusionModifiers.merge(
                current,
                List.of(new InfusionModifiers.Bonus<>("armor", new AttributeModifier(INFUSION_ID, "Infusion modifier", 4, Operation.ADDITION))));

        assertEquals(List.of(3.0, 4.0), merged.get("armor").stream().map(AttributeModifier::getAmount).sorted().toList());
        assertEquals(List.of(), List.copyOf(merged.get("attack_damage")));
    }

    @Test
    void bonusesForOtherAttributesAreAddedNextToTheCurrentModifiers() {
        Multimap<String, AttributeModifier> current = HashMultimap.create();
        current.put("armor", new AttributeModifier(ARMOR_ID, "Armor modifier", 3, Operation.ADDITION));

        Multimap<String, AttributeModifier> merged = InfusionModifiers.merge(
                current,
                List.of(new InfusionModifiers.Bonus<>("armor_toughness", new AttributeModifier(INFUSION_ID, "Infusion modifier", 1, Operation.ADDITION))));

        assertEquals(List.of(ARMOR_ID), merged.get("armor").stream().map(AttributeModifier::getId).toList());
        assertEquals(List.of(INFUSION_ID), merged.get("armor_toughness").stream().map(AttributeModifier::getId).toList());
    }

    @Test
    void storedHeadModifiersAreClearedSoTheyAreNotWrittenTwice() {
        CompoundTag itemTag = new CompoundTag();
        ListTag stored = new ListTag();
        stored.add(storedModifier("head"));
        stored.add(storedModifier(null));
        stored.add(storedModifier("mainhand"));
        itemTag.put("AttributeModifiers", stored);

        InfusionModifiers.removeStoredModifiers(itemTag, EquipmentSlot.HEAD);

        ListTag left = itemTag.getList("AttributeModifiers", Tag.TAG_COMPOUND);
        assertEquals(List.of("mainhand"), left.stream().map(entry -> ((CompoundTag) entry).getString("Slot")).toList());
    }

    private static CompoundTag storedModifier(String slot) {
        CompoundTag modifier = new AttributeModifier(ARMOR_ID, "Armor modifier", 3, Operation.ADDITION).save();
        modifier.putString("AttributeName", "minecraft:generic.armor");
        if (slot != null) modifier.putString("Slot", slot);
        return modifier;
    }
}
