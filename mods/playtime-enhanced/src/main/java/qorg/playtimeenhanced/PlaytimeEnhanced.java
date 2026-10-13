package qorg.playtimeenhanced;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import qorg.playtimeenhanced.command.PlaytimeCommand;
import qorg.playtimeenhanced.config.PlaytimeEnhancedConfig;
import qorg.playtimeenhanced.tracking.PlaytimeTracker;

public final class PlaytimeEnhanced implements ClientModInitializer {
	private static final Logger LOGGER = LoggerFactory.getLogger("playtime-enhanced");

	@Override
	public void onInitializeClient() {
		PlaytimeTracker.load();
		PlaytimeEnhancedConfig.initialize();
		PlaytimeCommand.register();
		ClientTickEvents.END_CLIENT_TICK.register(PlaytimeTracker::tick);
		ClientPlayConnectionEvents.DISCONNECT.register((_, _) -> PlaytimeTracker.save());
		ClientLifecycleEvents.CLIENT_STOPPING.register(_ -> PlaytimeTracker.save());
		LOGGER.info("Playtime Enhanced initialized");
	}
}
