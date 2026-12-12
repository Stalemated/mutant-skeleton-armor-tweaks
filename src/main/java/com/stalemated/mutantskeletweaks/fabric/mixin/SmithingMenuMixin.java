package com.stalemated.mutantskeletweaks.fabric.mixin;

//? if fabric {
import com.stalemated.lib.mixin.RequiresMod;
import com.stalemated.mutantskeletweaks.fabric.compat.eldritchend.SkullInfusion;
import net.minecraft.world.inventory.SmithingMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@RequiresMod("eldritch_end")
@Mixin(value = SmithingMenu.class, priority = 500)
public abstract class SmithingMenuMixin {

    @Inject(method = "createResult", at = @At("HEAD"), cancellable = true)
    private void mutant_skeleton_armor_tweaks$infuseSkull(CallbackInfo ci) {
        SmithingMenu menu = (SmithingMenu) (Object) this;
        Optional<ItemStack> infused = SkullInfusion.infuse(
                menu.getSlot(SmithingMenu.TEMPLATE_SLOT).getItem(),
                menu.getSlot(SmithingMenu.BASE_SLOT).getItem(),
                menu.getSlot(SmithingMenu.ADDITIONAL_SLOT).getItem());
        if (infused.isEmpty()) return;

        menu.getSlot(SmithingMenu.RESULT_SLOT).setByPlayer(infused.get());
        ci.cancel();
    }
}
//?}
