package com.yaru.tooltipscaler.mixin;

import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import org.joml.Vector2ic;
import org.joml.Vector2i;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(ClientTooltipPositioner.class)
public interface TooltipPositionerMixin {


    @Inject(
            method = "positionTooltip",
            at = @At("RETURN"),
            cancellable = true
    )
    private void clampTooltipTop(
            int screenWidth,
            int screenHeight,
            int x,
            int y,
            int tooltipWidth,
            int tooltipHeight,
            CallbackInfoReturnable<Vector2ic> cir
    ) {

        Vector2ic original = cir.getReturnValue();


        int fixedY = Math.max(
                4,
                original.y()
        );


        if (fixedY != original.y()) {

            cir.setReturnValue(
                    new Vector2i(
                            original.x(),
                            fixedY
                    )
            );

        }
    }
}