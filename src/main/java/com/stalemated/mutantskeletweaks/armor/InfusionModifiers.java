package com.stalemated.mutantskeletweaks.armor;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public final class InfusionModifiers {
    private static final String STORED_MODIFIERS = "AttributeModifiers";
    private static final String STORED_SLOT = "Slot";

    private InfusionModifiers() {
    }

    public record Bonus<A>(A attribute, AttributeModifier modifier) {
    }

    public static <A> Multimap<A, AttributeModifier> merge(Multimap<A, AttributeModifier> current, List<Bonus<A>> bonuses) {
        Set<UUID> infusionIds = bonuses.stream().map(bonus -> bonus.modifier().getId()).collect(Collectors.toSet());

        Multimap<A, AttributeModifier> merged = HashMultimap.create(current);
        merged.values().removeIf(modifier -> infusionIds.contains(modifier.getId()));
        bonuses.forEach(bonus -> merged.put(bonus.attribute(), bonus.modifier()));
        return merged;
    }

    public static void removeStoredModifiers(CompoundTag itemTag, EquipmentSlot slot) {
        if (itemTag == null || !itemTag.contains(STORED_MODIFIERS, Tag.TAG_LIST)) return;

        ListTag stored = itemTag.getList(STORED_MODIFIERS, Tag.TAG_COMPOUND);
        stored.removeIf(entry -> appliesTo((CompoundTag) entry, slot));
    }

    private static boolean appliesTo(CompoundTag storedModifier, EquipmentSlot slot) {
        return !storedModifier.contains(STORED_SLOT, Tag.TAG_STRING) || storedModifier.getString(STORED_SLOT).equals(slot.getName());
    }
}
