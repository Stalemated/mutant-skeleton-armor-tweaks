package com.stalemated.mutantskeletweaks.fabric.compat.eldritchend;

//? if fabric {
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.stalemated.mutantskeletweaks.armor.MutantSkeletonArmor;
import elocindev.eldritch_end.api.infusion.InfusableItemMaterial;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.Collection;

public class EldritchEndCompatManager {
    public static boolean applyInfusion(ItemStack base, ItemStack candidate, ItemStack addition, Slot outputSlot) {
        if (addition.isEmpty() || base.isEmpty() || candidate.isEmpty()) return false;

        if (!MutantSkeletonArmor.isSkull(candidate)) return false;

        if (addition.getItem() instanceof InfusableItemMaterial material) {
            if (material.getInfusionTemplate() != base.getItem()) return false;
            if (!material.applyToArmor() || !material.isInfusable()) return false;

            CompoundTag existingInfusion = candidate.copy().getOrCreateTagElement("eldritch_infusions");
            boolean isAlreadyInfused = existingInfusion.getBoolean("isInfused");

            if (isAlreadyInfused && !material.canSwapInfusionTo().contains(existingInfusion.getString("materialIdentifier"))) return false;

            ItemStack potentialResult = candidate.copy();
            CompoundTag nbt = potentialResult.getOrCreateTagElement("eldritch_infusions");

            nbt.putBoolean("isInfused", true);
            nbt.putString("currentInfusion", BuiltInRegistries.ITEM.getKey(addition.getItem()).getPath());
            nbt.putString("materialIdentifier", BuiltInRegistries.ITEM.getKey(addition.getItem()).toString());

            /* Future implementation (Eldritch End natively handles attribute scaling and dynamic changes via tag)
            *  Probably will need to redo the entire API over there to abstract everything
            *  away and just have items be able to get registered as infusable
            */
            // nbt.putString("infusionSlot", EquipmentSlot.HEAD.getName());

            oldInfusionImpl(potentialResult, material, addition);

            outputSlot.setByPlayer(potentialResult);
            return true;
        }

        return false;
    }

    public static void oldInfusionImpl(ItemStack potentialResult, InfusableItemMaterial material, ItemStack addition) {
        EquipmentSlot slot = EquipmentSlot.HEAD;

        Multimap<Attribute, AttributeModifier> originalModifiers = HashMultimap.create();
        originalModifiers.putAll(potentialResult.getAttributeModifiers(slot));

        Multimap<Attribute, AttributeModifier> mergedModifiers = HashMultimap.create(originalModifiers);

        for (var holder : material.getInfusionAttributes()) {
            AttributeModifier newModifier = new AttributeModifier(
                    material.getInfusionUUID(addition, slot),
                    "Infusion modifier",
                    holder.amount,
                    holder.operation
            );

            if (holder.attribute.equals(Attributes.ATTACK_DAMAGE) || holder.attribute.equals(Attributes.ATTACK_SPEED)) {
                Collection<AttributeModifier> existingModifiers = mergedModifiers.get(holder.attribute);
                AttributeModifier toReplace = null;

                for (AttributeModifier existingModifier : existingModifiers) {
                    if (existingModifier.getId().equals(newModifier.getId())) {
                        toReplace = existingModifier;
                        break;
                    }
                }

                if (toReplace != null) {
                    mergedModifiers.remove(holder.attribute, toReplace);
                    mergedModifiers.put(holder.attribute, new AttributeModifier(
                            toReplace.getId(),
                            toReplace.getName(),
                            toReplace.getAmount() + newModifier.getAmount(),
                            toReplace.getOperation()
                    ));
                } else {
                    mergedModifiers.put(holder.attribute, newModifier);
                }
            } else {
                mergedModifiers.put(holder.attribute, newModifier);
            }
        }

        for (var entry : mergedModifiers.entries()) {
            Attribute attribute = entry.getKey();
            AttributeModifier modifier = entry.getValue();

            potentialResult.addAttributeModifier(attribute, modifier, slot);
        }
    }
}
//?}
