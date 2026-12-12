package com.stalemated.mutantskeletweaks.fabric.compat.eldritchend;

//? if fabric {
import com.google.common.collect.Multimap;
import com.stalemated.mutantskeletweaks.armor.InfusionModifiers;
import com.stalemated.mutantskeletweaks.armor.MutantSkeletonArmor;
import elocindev.eldritch_end.api.infusion.InfusableItemMaterial;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class SkullInfusion {
    private static final String INFUSIONS_TAG = "eldritch_infusions";
    private static final String MODIFIER_NAME = "Infusion modifier";
    private static final EquipmentSlot SKULL_SLOT = EquipmentSlot.HEAD;
    private static final Set<Attribute> ATTRIBUTES_SUMMED_BY_ID = Set.of(Attributes.ATTACK_DAMAGE, Attributes.ATTACK_SPEED);

    private SkullInfusion() {
    }

    public static Optional<ItemStack> infuse(ItemStack template, ItemStack skull, ItemStack material) {
        if (template.isEmpty() || skull.isEmpty() || material.isEmpty()) return Optional.empty();
        if (!MutantSkeletonArmor.isSkull(skull)) return Optional.empty();
        if (!(material.getItem() instanceof InfusableItemMaterial infusion)) return Optional.empty();
        if (!accepts(infusion, template, skull)) return Optional.empty();

        ItemStack infused = skull.copy();
        writeInfusionTag(infused, material.getItem());
        addInfusionModifiers(infused, infusion, material);
        return Optional.of(infused);
    }

    private static boolean accepts(InfusableItemMaterial infusion, ItemStack template, ItemStack skull) {
        if (infusion.getInfusionTemplate() != template.getItem()) return false;
        if (!infusion.applyToArmor() || !infusion.isInfusable()) return false;

        CompoundTag currentInfusion = skull.getTagElement(INFUSIONS_TAG);
        if (currentInfusion == null || !currentInfusion.getBoolean("isInfused")) return true;
        return infusion.canSwapInfusionTo().contains(currentInfusion.getString("materialIdentifier"));
    }

    private static void writeInfusionTag(ItemStack infused, Item material) {
        CompoundTag nbt = infused.getOrCreateTagElement(INFUSIONS_TAG);
        ResourceLocation materialId = BuiltInRegistries.ITEM.getKey(material);

        nbt.putBoolean("isInfused", true);
        nbt.putString("currentInfusion", materialId.getPath());
        nbt.putString("materialIdentifier", materialId.toString());

        /* Future implementation (Eldritch End natively handles attribute scaling and dynamic changes via tag)
        *  Probably will need to redo the entire API over there to abstract everything
        *  away and just have items be able to get registered as infusable
        */
        // nbt.putString("infusionSlot", EquipmentSlot.HEAD.getName());
    }

    private static void addInfusionModifiers(ItemStack infused, InfusableItemMaterial infusion, ItemStack material) {
        List<InfusionModifiers.Bonus<Attribute>> bonuses = infusion.getInfusionAttributes().stream()
                .map(holder -> new InfusionModifiers.Bonus<>(holder.attribute, new AttributeModifier(infusion.getInfusionUUID(material, SKULL_SLOT), MODIFIER_NAME, holder.amount, holder.operation)))
                .toList();

        Multimap<Attribute, AttributeModifier> merged = InfusionModifiers.merge(infused.getAttributeModifiers(SKULL_SLOT), bonuses, ATTRIBUTES_SUMMED_BY_ID::contains);
        merged.forEach((attribute, modifier) -> infused.addAttributeModifier(attribute, modifier, SKULL_SLOT));
    }
}
//?}
