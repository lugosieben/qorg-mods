package qorg.daycountercommand;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import qorg.daycountercommand.command.DayCountCommand;

public final class DayCounterCommand implements ClientModInitializer {
	private static final Logger LOGGER = LoggerFactory.getLogger("day-counter-command");

	@Override
	public void onInitializeClient() {
		DayCountCommand.register();
		LOGGER.info("Day Counter Command initialized");
	}
}
