package com.yaru.tooltipscaler.mixin;

import com.yaru.tooltipscaler.tooltip.TooltipScrollManager;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;


@Mixin(GuiGraphicsExtractor.class)
public class TooltipStorageMixin {


    @Inject(
            method = "setTooltipForNextFrameInternal",
            at = @At("HEAD")
    )
    private void captureTooltip(
            Font font,
            List<ClientTooltipComponent> lines,
            int xo,
            int yo,
            ClientTooltipPositioner positioner,
            @Nullable Identifier style,
            boolean replaceExisting,
            CallbackInfo ci
    ) {

        TooltipScrollManager.tooltipShown();

    }
}