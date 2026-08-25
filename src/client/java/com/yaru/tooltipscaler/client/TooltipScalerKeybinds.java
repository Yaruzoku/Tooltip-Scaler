package com.yaru.tooltipscaler.client;

import com.yaru.tooltipscaler.config.TooltipConfigManager;
import com.yaru.tooltipscaler.screen.TooltipScalerScreen;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class TooltipScalerKeybinds {

    private static boolean wasPressed = false;


    public static void register() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            long window = client.getWindow().handle();

            int key = TooltipConfigManager.CONFIG.keybind;

            boolean pressed =
                    GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS;


            if (pressed && !wasPressed) {

                Minecraft minecraft = Minecraft.getInstance();


                if (minecraft.gui.screen() instanceof TooltipScalerScreen screen) {


                    if (!screen.isWaitingForKey()) {

                        screen.handleKeybindToggle();

                    }


                } else {

                    minecraft.gui.setScreen(
                            new TooltipScalerScreen(
                                    minecraft.gui.screen()
                            )
                    );
                }
            }


            wasPressed = pressed;

        });

    }

}