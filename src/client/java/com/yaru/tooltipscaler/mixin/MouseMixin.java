package com.yaru.tooltipscaler.mixin;

import com.yaru.tooltipscaler.tooltip.TooltipScrollManager;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(MouseHandler.class)
public class MouseMixin {


    @Inject(
            method = "onScroll",
            at = @At("HEAD"),
            cancellable = true
    )
    private void onScroll(
            long window,
            double horizontal,
            double vertical,
            CallbackInfo ci
    ) {

        if (TooltipScrollManager.isTooltipActive()) {

            TooltipScrollManager.scroll(
                    vertical > 0 ? -1 : 1
            );

            ci.cancel();
        }
    }
}