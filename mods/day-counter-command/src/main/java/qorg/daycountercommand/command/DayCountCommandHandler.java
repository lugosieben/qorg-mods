package qorg.daycountercommand.command;

import java.util.Optional;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.clock.ClockManager;
import net.minecraft.world.timeline.Timeline;
import net.minecraft.world.timeline.Timelines;
import qorg.qommons.world.WorldIdentity;

public final class DayCountCommandHandler {
	private DayCountCommandHandler() {
	}

	public static int showDayCount(FabricClientCommandSource source) {
		ClientLevel level = source.getClient().level;
		if (level == null) {
			source.sendError(Component.translatable("day-counter-command.output.not_in_world"));
			return 0;
		}
		ClockManager clockManager = level.clockManager();
		Optional<Holder.Reference<Timeline>> timeline = level.registryAccess().get(Timelines.OVERWORLD_DAY);
		if (timeline.isEmpty()) {
			source.sendError(Component.translatable("day-counter-command.output.no_timeline"));
			return 0;
		}
		long day = (long) timeline.get().value().getPeriodCount(clockManager) + 1;
		WorldIdentity identity = WorldIdentity.current(source.getClient());
		String key = identity != null && identity.local() ? "day-counter-command.output.day_world" : "day-counter-command.output.day_server";
		source.sendFeedback(Component.translatable(key, day));
		return 1;
	}
}
