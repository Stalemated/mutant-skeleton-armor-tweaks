package com.stalemated.mutantskeletweaks.handler;

import com.stalemated.lib.util.ResourceIds;
import com.stalemated.mutantskeletweaks.config.MSATConfigRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import static com.stalemated.mutantskeletweaks.registry.ArmorRegistry.skullItem;

public class ArmorEffectsHandler {
    private static final TagKey<Item> RANGED_WEAPON_TAG = TagKey.create(Registries.ITEM, ResourceIds.of("c", "ranged_weapons"));

    public static boolean shouldApplyEffect(ArmorItem.Type type) {
        if (type == ArmorItem.Type.BOOTS) {
            return MSATConfigRegistry.CONFIG.get().enableBootsEffect;
        } else if (type == ArmorItem.Type.LEGGINGS) {
            return MSATConfigRegistry.CONFIG.get().enableLeggingsEffect;
        }
        return true;
    }

    public static Item getDrawSpeedItem(ItemStack instance) {
        Item checkedItem = instance.getItem();

        if (!MSATConfigRegistry.CONFIG.get().enableChestplateDrawSpeed) {
            return Items.AIR;
        }

        if (!MSATConfigRegistry.CONFIG.get().enableChestplateCrossbowTweak) {
            return checkedItem;
        }

        if (instance.is(RANGED_WEAPON_TAG) || checkedItem == Items.CROSSBOW) {
            return Items.BOW;
        }

        return checkedItem;
    }

    public static ItemStack getSkullStack(Player player) {
        ItemStack realItemStack = player.getItemBySlot(EquipmentSlot.HEAD);

        if (realItemStack.is(skullItem) && !MSATConfigRegistry.CONFIG.get().enableSkullMultishot) {
            return ItemStack.EMPTY;
        }

        return realItemStack;
    }
}
