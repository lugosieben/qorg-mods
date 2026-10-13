package qorg.playtimeenhanced.command;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public final class PlaytimeCommandTree {
	private PlaytimeCommandTree() {
	}

	public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
		dispatcher.register(ClientCommands.literal("playtime-enhanced")
				.executes(context -> PlaytimeCommandHandler.showPlaytime(context.getSource())));
	}
}
