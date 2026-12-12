package com.stalemated.mutantskeletweaks.handler;

import com.stalemated.mutantskeletweaks.config.ConfigManager;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import static com.stalemated.mutantskeletweaks.registry.ArmorRegistry.skullItem;

public class ArmorEffectsHandler {
    private static final TagKey<Item> RANGED_WEAPON_TAG = TagKey.create(Registries.ITEM, new ResourceLocation("c", "ranged_weapons"));

    public static boolean shouldApplyEffect(ArmorItem.Type type) {
        if (type == ArmorItem.Type.BOOTS) {
            return ConfigManager.MANAGER.getActiveConfig().enableBootsEffect;
        } else if (type == ArmorItem.Type.LEGGINGS) {
            return ConfigManager.MANAGER.getActiveConfig().enableLeggingsEffect;
        }
        return true;
    }

    public static Item getDrawSpeedItem(ItemStack instance) {
        Item checkedItem = instance.getItem();

        if (!ConfigManager.MANAGER.getActiveConfig().enableChestplateDrawSpeed) {
            return Items.AIR;
        }

        if (!ConfigManager.MANAGER.getActiveConfig().enableChestplateCrossbowTweak) {
            return checkedItem;
        }

        if (instance.is(RANGED_WEAPON_TAG) || checkedItem == Items.CROSSBOW) {
            return Items.BOW;
        }

        return checkedItem;
    }

    public static ItemStack getSkullStack(Player player) {
        ItemStack realItemStack = player.getItemBySlot(EquipmentSlot.HEAD);

        if (realItemStack.is(skullItem) && !ConfigManager.MANAGER.getActiveConfig().enableSkullMultishot) {
            return ItemStack.EMPTY;
        }

        return realItemStack;
    }
}
