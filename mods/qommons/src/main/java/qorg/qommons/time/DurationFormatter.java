package qorg.qommons.time;

public final class DurationFormatter {
	private static final long SECONDS_PER_MINUTE = 60;
	private static final long SECONDS_PER_HOUR = 60 * SECONDS_PER_MINUTE;
	private static final long SECONDS_PER_DAY = 24 * SECONDS_PER_HOUR;

	private DurationFormatter() {
	}

	public static String format(long totalSeconds) {
		long remaining = Math.max(0, totalSeconds);
		long days = remaining / SECONDS_PER_DAY;
		remaining %= SECONDS_PER_DAY;
		long hours = remaining / SECONDS_PER_HOUR;
		remaining %= SECONDS_PER_HOUR;
		long minutes = remaining / SECONDS_PER_MINUTE;
		long seconds = remaining % SECONDS_PER_MINUTE;

		long[] values = {days, hours, minutes, seconds};
		String[] units = {"d", "h", "m", "s"};
		StringBuilder result = new StringBuilder();
		int shown = 0;
		for (int index = 0; index < values.length && shown < 2; index++) {
			if (values[index] <= 0) continue;
			if (shown > 0) result.append(' ');
			result.append(values[index]).append(units[index]);
			shown++;
		}
		if (shown == 0) return "0s";
		return result.toString();
	}
}
