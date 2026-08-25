package com.yaru.tooltipscaler.screen;

import com.yaru.tooltipscaler.config.TooltipConfigManager;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

public class TooltipScalerScreen extends Screen {

    private final @Nullable Screen parent;

    private Button keybindButton;
    private boolean waitingForKey = false;
    private int oldKeybind;


    public TooltipScalerScreen(@Nullable Screen parent) {
        super(Component.literal("Tooltip Scaler"));
        this.parent = parent;
    }


    @Override
    protected void init() {

        super.init();

        int centerX = this.width / 2;


        // Enable toggle
        this.addRenderableWidget(
                Button.builder(
                                Component.literal(
                                        "Enabled: " +
                                                TooltipConfigManager.CONFIG.enabled
                                ),
                                button -> {

                                    TooltipConfigManager.CONFIG.enabled =
                                            !TooltipConfigManager.CONFIG.enabled;

                                    button.setMessage(
                                            Component.literal(
                                                    "Enabled: " +
                                                            TooltipConfigManager.CONFIG.enabled
                                            )
                                    );

                                    TooltipConfigManager.save();
                                }
                        )
                        .bounds(
                                centerX - 100,
                                this.height / 2 - 70,
                                200,
                                20
                        )
                        .build()
        );


        // Scale slider
        this.addRenderableWidget(
                new ScaleSlider(
                        centerX - 100,
                        this.height / 2 - 30,
                        200,
                        20,
                        TooltipConfigManager.CONFIG.scale
                )
        );


        // Keybind button
        keybindButton = Button.builder(
                        getKeyName(),
                        button -> {

                            if (waitingForKey) {

                                waitingForKey = false;

                                button.setMessage(
                                        getKeyName()
                                );

                                return;
                            }


                            oldKeybind =
                                    TooltipConfigManager.CONFIG.keybind;


                            waitingForKey = true;


                            button.setMessage(
                                    Component.literal(
                                            "Press a key... (ESC cancel)"
                                    )
                            );
                        }
                )
                .bounds(
                        centerX - 100,
                        this.height / 2 + 10,
                        200,
                        20
                )
                .build();


        this.addRenderableWidget(
                keybindButton
        );


        // Reset button
        this.addRenderableWidget(
                Button.builder(
                                Component.literal(
                                        "Reset Defaults"
                                ),
                                button -> {

                                    TooltipConfigManager.CONFIG.enabled = true;
                                    TooltipConfigManager.CONFIG.scale = 0.5f;
                                    TooltipConfigManager.CONFIG.keybind =
                                            GLFW.GLFW_KEY_RIGHT_SHIFT;


                                    TooltipConfigManager.save();


                                    this.minecraft.gui.setScreen(
                                            new TooltipScalerScreen(parent)
                                    );
                                }
                        )
                        .bounds(
                                centerX - 100,
                                this.height / 2 + 50,
                                200,
                                20
                        )
                        .build()
        );
    }


    private Component getKeyName() {

        String name = GLFW.glfwGetKeyName(
                TooltipConfigManager.CONFIG.keybind,
                0
        );


        if (name == null) {

            if (TooltipConfigManager.CONFIG.keybind ==
                    GLFW.GLFW_KEY_RIGHT_SHIFT) {

                name = "RIGHT SHIFT";

            } else {

                name = String.valueOf(
                        TooltipConfigManager.CONFIG.keybind
                );
            }
        }


        return Component.literal(
                "Key: " + name.toUpperCase()
        );
    }


    // Used by TooltipScalerKeybinds if needed
    public void handleKeybindToggle() {

        if (waitingForKey) {

            waitingForKey = false;

            TooltipConfigManager.CONFIG.keybind =
                    oldKeybind;


            keybindButton.setMessage(
                    getKeyName()
            );

            return;
        }


        this.minecraft.gui.setScreen(null);
    }


    @Override
    public boolean keyPressed(KeyEvent event) {

        if (waitingForKey) {

            int key = event.key();


            // ESC cancels
            if (key == GLFW.GLFW_KEY_ESCAPE) {

                TooltipConfigManager.CONFIG.keybind =
                        oldKeybind;


                waitingForKey = false;


                keybindButton.setMessage(
                        getKeyName()
                );


                return true;
            }


            TooltipConfigManager.CONFIG.keybind =
                    key;


            TooltipConfigManager.save();


            waitingForKey = false;


            keybindButton.setMessage(
                    getKeyName()
            );


            return true;
        }


        return super.keyPressed(event);
    }


    @Override
    public void onClose() {

        if (waitingForKey) {

            TooltipConfigManager.CONFIG.keybind =
                    oldKeybind;

            waitingForKey = false;
        }


        this.minecraft.gui.setScreen(parent);
    }

    public boolean isWaitingForKey() {
        return waitingForKey;
    }

    private static class ScaleSlider extends AbstractSliderButton {


        public ScaleSlider(
                int x,
                int y,
                int width,
                int height,
                float scale
        ) {

            super(
                    x,
                    y,
                    width,
                    height,
                    Component.literal("Scale"),
                    (scale - 0.1f) / (3.0f - 0.1f)
            );

            updateMessage();
        }


        @Override
        protected void updateMessage() {

            this.setMessage(
                    Component.literal(
                            String.format(
                                    "Scale: %.2f",
                                    getScale()
                            )
                    )
            );
        }


        @Override
        protected void applyValue() {

            TooltipConfigManager.CONFIG.scale =
                    getScale();

            TooltipConfigManager.save();
        }


        private float getScale() {

            return (float) (
                    0.1 + this.value * (3.0 - 0.1)
            );
        }
    }
}