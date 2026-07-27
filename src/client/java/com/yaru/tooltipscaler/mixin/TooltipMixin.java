package com.yaru.tooltipscaler.mixin;

import com.yaru.tooltipscaler.config.TooltipConfigManager;
import com.yaru.tooltipscaler.tooltip.TooltipScrollManager;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2fStack;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;


@Mixin(GuiGraphicsExtractor.class)
public class TooltipMixin {

    @Shadow
    @Final
    private Matrix3x2fStack pose;


    @ModifyVariable(
            method = "tooltip",
            at = @At(
                    value = "STORE"
            ),
            ordinal = 0
    )
    private Vector2ic clampTooltipPosition(Vector2ic position) {

        if (position.y() < 4) {

            return new Vector2i(
                    position.x(),
                    4
            );

        }

        return position;
    }

    @Inject(
            method = "tooltip",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/joml/Matrix3x2fStack;pushMatrix()Lorg/joml/Matrix3x2fStack;",
                    shift = At.Shift.AFTER
            )
    )
    private void onTooltip(
            Font font,
            List<ClientTooltipComponent> lines,
            int xo,
            int yo,
            ClientTooltipPositioner positioner,
            @Nullable Identifier style,
            CallbackInfo ci
    ) {

        if (!TooltipConfigManager.CONFIG.enabled) {
            return;
        }


        float scale = TooltipConfigManager.CONFIG.scale;
        int offset = TooltipScrollManager.getOffset();


        pose.translate(
                xo,
                yo + offset
        );

        pose.scale(
                scale,
                scale
        );

        pose.translate(
                -xo,
                -yo
        );
    }
}