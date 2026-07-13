package com.example.actionrpgqol.client;

import com.example.actionrpgqol.ModMain;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Registers the custom "Lock-On" key binding.
 *
 * IMPORTANT: {@link RegisterKeyMappingsEvent} fires on the MOD event bus, not the
 * Forge (game) event bus, so this subscriber explicitly targets {@code Bus.MOD}.
 */
@Mod.EventBusSubscriber(modid = ModMain.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class KeyMappingHandler {

    private static final String CATEGORY = "key.categories.actionrpgqol";

    /**
     * Held-key binding used to engage the lock-on camera system.
     * Default: X. Conflict context is "in-game" only by default behavior of KeyMapping.
     */
    public static final KeyMapping LOCK_ON_KEY = new KeyMapping(
            "key.actionrpgqol.lockon",
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_X,
            CATEGORY
    );

    private KeyMappingHandler() {
    }

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(LOCK_ON_KEY);
    }
}
