package qorg.playtimeenhanced.command;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

public final class PlaytimeCommand {
	private PlaytimeCommand() {
	}

	public static void register() {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, _) -> PlaytimeCommandTree.register(dispatcher));
	}
}
