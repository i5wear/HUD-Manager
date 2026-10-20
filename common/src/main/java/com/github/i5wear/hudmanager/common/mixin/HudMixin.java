package com.github.i5wear.hudmanager.common.mixin;

import com.github.i5wear.hudmanager.common.config.ModOptions;
import com.github.i5wear.hudmanager.common.render.HudManager;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Hud.class)
public abstract class HudMixin {

    @WrapMethod(method = "extractHotbarAndDecorations")
    private void wrapFabricHotbarGroup(GuiGraphicsExtractor graphics, DeltaTracker tracker, Operation<Void> original) {
        HudManager.CURRENT = ModOptions.INSTANCE.HotbarGroup;
        if (HudManager.CURRENT.Display)
            original.call(graphics, tracker);
        HudManager.CURRENT = HudManager.DEFAULT;
    }
}
