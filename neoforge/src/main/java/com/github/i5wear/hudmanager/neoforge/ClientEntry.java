package com.github.i5wear.hudmanager.neoforge;

import com.github.i5wear.hudmanager.common.config.ModOptions;
import com.github.i5wear.hudmanager.common.config.ModOptionsScreen;
import com.github.i5wear.hudmanager.common.render.HudManager;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.RegisterHudLayersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;

import java.util.Map;
import java.util.stream.Stream;

@Mod(value = "hudmanager", dist = Dist.CLIENT)
public final class ClientEntry {

    private static void modifyElement(RegisterHudLayersEvent event) {
        Stream.of(
            Map.entry(VanillaHudLayers.CROSSHAIR, ModOptions.INSTANCE.Crosshair),
            Map.entry(VanillaHudLayers.HOTBAR, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.PLAYER_HEALTH, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.ARMOR_LEVEL, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.FOOD_LEVEL, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.VEHICLE_HEALTH, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.AIR_LEVEL, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.CONTEXTUAL_INFO_BAR_BACKGROUND, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.EXPERIENCE_LEVEL, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.CONTEXTUAL_INFO_BAR, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.SELECTED_ITEM_NAME, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.SPECTATOR_TOOLTIP, ModOptions.INSTANCE.HotbarGroup),
            Map.entry(VanillaHudLayers.EFFECTS, ModOptions.INSTANCE.StatusEffect),
            Map.entry(VanillaHudLayers.BOSS_OVERLAY, ModOptions.INSTANCE.BossBar),
            Map.entry(VanillaHudLayers.SCOREBOARD_SIDEBAR, ModOptions.INSTANCE.Scoreboard),
            Map.entry(VanillaHudLayers.OVERLAY_MESSAGE, ModOptions.INSTANCE.ActionBar),
            Map.entry(VanillaHudLayers.TITLE, ModOptions.INSTANCE.ScreenTitle),
            Map.entry(VanillaHudLayers.TAB_LIST, ModOptions.INSTANCE.PlayerList)
        ).forEach(
            entry -> event.wrapLayer(
                entry.getKey(), original -> graphics -> {
                    HudManager.CURRENT = entry.getValue();
                    if (HudManager.CURRENT.Display)
                        original.render(graphics);
                    HudManager.CURRENT = HudManager.DEFAULT;
                }
            )
        );
    }

    public ClientEntry(ModContainer container) {
        ModOptions.DIRECTORY = FMLPaths.CONFIGDIR.get();
        ModOptions.load(); ModOptions.save();
        container.getEventBus().addListener(ClientEntry::modifyElement);
        container.registerExtensionPoint(IConfigScreenFactory.class, ModOptionsScreen::new);
    }
}