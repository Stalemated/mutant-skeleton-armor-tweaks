package com.stalemated.mutantskeletweaks.fabric.mixin;

//? if fabric {
import com.stalemated.lib.mixin.RequiresMod;
import com.stalemated.mutantskeletweaks.fabric.compat.eldritchend.EldritchEndCompatManager;
import net.minecraft.world.inventory.SmithingMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@RequiresMod("eldritch_end")
@Mixin(value = SmithingMenu.class, priority = 500)
public abstract class SmithingScreenHandlerMixin {

    @Inject(method = "createResult", at = @At("HEAD"), cancellable = true)
    private void mutant_skeleton_armor_tweaks$createResultCompatUpdated(CallbackInfo ci) {
        SmithingMenu ths = (SmithingMenu) (Object) this;

        ItemStack base = ths.getSlot(0).getItem();
        ItemStack candidate = ths.getSlot(1).getItem();
        ItemStack addition = ths.getSlot(2).getItem();

        if (EldritchEndCompatManager.applyInfusion(base, candidate, addition, ths.getSlot(3))) {
            ci.cancel();
        }
    }
}
//?}
