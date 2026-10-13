package qorg.playtimeenhanced.config;

import net.minecraft.network.chat.Component;
import qorg.playtimeenhanced.tracking.PlaytimeTracker;
import qorg.qommons.config.ConfigManager;
import qorg.qommons.config.ConfigSpec;
import qorg.qommons.config.value.ConfigValue;
import qorg.qommons.time.DurationFormatter;

public final class PlaytimeEnhancedConfig {
	public static final ConfigSpec SPEC = ConfigSpec.create("playtime-enhanced");
	public static final ConfigSpec.Entry<Boolean> SHOW_TRACKING_NOTE = SPEC.define("show_tracking_note", ConfigValue.bool(true));

	private PlaytimeEnhancedConfig() {
	}

	public static void initialize() {
		SPEC.setInfoSupplier(() -> Component.translatable("playtime-enhanced.output.instance",
				DurationFormatter.format(PlaytimeTracker.instanceTotalSeconds()),
				DurationFormatter.format(PlaytimeTracker.instanceInGameSeconds()),
				DurationFormatter.format(PlaytimeTracker.instanceMenuSeconds())));
		ConfigManager.register(SPEC);
	}
}
