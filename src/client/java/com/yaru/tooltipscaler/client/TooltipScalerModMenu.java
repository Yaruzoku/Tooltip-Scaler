package com.yaru.tooltipscaler.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import com.yaru.tooltipscaler.screen.TooltipScalerScreen;

public class TooltipScalerModMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {

        return TooltipScalerScreen::new;
    }
}