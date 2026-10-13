package qorg.daycountercommand.command;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

public final class DayCountCommand {
	private DayCountCommand() {
	}

	public static void register() {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, _) -> DayCountCommandTree.register(dispatcher));
	}
}
