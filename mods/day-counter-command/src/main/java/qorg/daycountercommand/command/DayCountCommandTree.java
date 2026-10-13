package qorg.daycountercommand.command;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public final class DayCountCommandTree {
	private DayCountCommandTree() {
	}

	public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
		dispatcher.register(ClientCommands.literal("daycount")
				.executes(context -> DayCountCommandHandler.showDayCount(context.getSource())));
	}
}
