package com.yaru.tooltipscaler.client;

import com.yaru.tooltipscaler.config.TooltipConfigManager;
import com.yaru.tooltipscaler.tooltip.TooltipScrollManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class TooltipScalerClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {

		TooltipConfigManager.load();

		TooltipScalerKeybinds.register();

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			TooltipScrollManager.endFrame();
		});
	}
}