package qorg.playtimeenhanced.tracking;

import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import qorg.qommons.world.WorldIdentity;

public final class PlaytimeTracker {
	private static final Logger LOGGER = LoggerFactory.getLogger("playtime-enhanced");
	private static final long MAX_TICK_MILLIS = 5_000;
	private static final int SAVE_INTERVAL_TICKS = 120;

	private static final PlaytimeStore STORE = new PlaytimeStore();
	private static long lastMillis = -1;
	private static long pendingMillis;
	private static int ticksSinceSave;

	private PlaytimeTracker() {
	}

	public static void load() {
		try {
			STORE.load();
		} catch (RuntimeException exception) {
			LOGGER.error("Failed to load playtime data, starting fresh", exception);
		}
	}

	public static void save() {
		try {
			STORE.save();
			ticksSinceSave = 0;
		} catch (RuntimeException exception) {
			LOGGER.error("Failed to save playtime data", exception);
		}
	}

	public static void tick(Minecraft minecraft) {
		long now = System.currentTimeMillis();
		if (lastMillis < 0) {
			lastMillis = now;
			return;
		}
		long deltaMillis = now - lastMillis;
		lastMillis = now;
		if (deltaMillis <= 0) return;
		accumulate(minecraft, Math.min(deltaMillis, MAX_TICK_MILLIS));
		if (++ticksSinceSave >= SAVE_INTERVAL_TICKS) save();
	}

	static void accumulate(Minecraft minecraft, long countedMillis) {
		pendingMillis += countedMillis;
		long countedSeconds = pendingMillis / 1000;
		if (countedSeconds <= 0) return;
		pendingMillis -= countedSeconds * 1000;
		STORE.addInstanceSeconds(countedSeconds);
		WorldIdentity identity = WorldIdentity.current(minecraft);
		if (identity != null) STORE.addInGameSeconds(identity, countedSeconds);
	}

	public static long instanceTotalSeconds() {
		return STORE.instanceTotalSeconds();
	}

	public static long instanceInGameSeconds() {
		return STORE.instanceInGameSeconds();
	}

	public static long instanceMenuSeconds() {
		return Math.max(0, STORE.instanceTotalSeconds() - STORE.instanceInGameSeconds());
	}

	public static PlaytimeStore.Entry worldEntry(String key) {
		return STORE.worldEntry(key);
	}
}
