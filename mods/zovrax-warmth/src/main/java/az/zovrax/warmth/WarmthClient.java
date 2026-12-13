package az.zovrax.warmth;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class WarmthClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        WarmthConfig.load();
        ClientTickEvents.END_CLIENT_TICK.register(WarmthTracker::tick);
    }
}
