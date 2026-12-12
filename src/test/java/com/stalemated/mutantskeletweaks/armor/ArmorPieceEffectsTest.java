package com.stalemated.mutantskeletweaks.armor;

import com.stalemated.mutantskeletweaks.config.MSATConfig;
import net.minecraft.world.item.ArmorItem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArmorPieceEffectsTest {
    @Test
    void leggingsAndBootsFollowTheirOwnToggle() {
        MSATConfig config = new MSATConfig();
        config.enableLeggingsEffect = false;

        assertFalse(ArmorPieceEffects.isEnabled(ArmorItem.Type.LEGGINGS, config));
        assertTrue(ArmorPieceEffects.isEnabled(ArmorItem.Type.BOOTS, config));

        config.enableLeggingsEffect = true;
        config.enableBootsEffect = false;

        assertTrue(ArmorPieceEffects.isEnabled(ArmorItem.Type.LEGGINGS, config));
        assertFalse(ArmorPieceEffects.isEnabled(ArmorItem.Type.BOOTS, config));
    }
}
