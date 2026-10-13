package qorg.playtimeenhanced.command;

import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import qorg.playtimeenhanced.config.PlaytimeEnhancedConfig;
import qorg.playtimeenhanced.tracking.PlaytimeStore;
import qorg.playtimeenhanced.tracking.PlaytimeTracker;
import qorg.qommons.time.DurationFormatter;
import qorg.qommons.world.WorldIdentity;

public final class PlaytimeCommandHandler {
	private PlaytimeCommandHandler() {
	}

	public static int showPlaytime(FabricClientCommandSource source) {
		source.sendFeedback(Component.translatable("playtime-enhanced.output.instance",
				DurationFormatter.format(PlaytimeTracker.instanceTotalSeconds()),
				DurationFormatter.format(PlaytimeTracker.instanceInGameSeconds()),
				DurationFormatter.format(PlaytimeTracker.instanceMenuSeconds()))
				.withColor(TextColor.GOLD));
		WorldIdentity identity = WorldIdentity.current(source.getClient());
		if (identity != null) {
			PlaytimeStore.Entry entry = PlaytimeTracker.worldEntry(identity.key());
			long seconds = entry == null ? 0 : entry.seconds();
			String key = identity.local() ? "playtime-enhanced.output.world" : "playtime-enhanced.output.server";
			source.sendFeedback(Component.translatable(key, DurationFormatter.format(seconds)).withColor(TextColor.GOLD));
		}
		if (PlaytimeEnhancedConfig.SHOW_TRACKING_NOTE.get()) {
			source.sendFeedback(Component.translatable("playtime-enhanced.output.note").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
		}
		return 1;
	}
}
