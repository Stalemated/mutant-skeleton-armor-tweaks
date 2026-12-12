package com.stalemated.mutantskeletweaks.armor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChestplateQuickChargeTest {
    @Test
    void bowsChargeFasterWhileDrawSpeedIsOn() {
        assertTrue(ChestplateQuickCharge.chargesFaster(true, false, true, false));
    }

    @Test
    void crossbowsChargeFasterOnlyWithTheCrossbowTweak() {
        assertTrue(ChestplateQuickCharge.chargesFaster(false, true, true, true));
        assertFalse(ChestplateQuickCharge.chargesFaster(false, true, true, false));
    }

    @Test
    void nothingChargesFasterWhileDrawSpeedIsOff() {
        assertFalse(ChestplateQuickCharge.chargesFaster(true, false, false, true));
        assertFalse(ChestplateQuickCharge.chargesFaster(false, true, false, true));
    }

    @Test
    void otherItemsNeverChargeFaster() {
        assertFalse(ChestplateQuickCharge.chargesFaster(false, false, true, true));
    }
}
