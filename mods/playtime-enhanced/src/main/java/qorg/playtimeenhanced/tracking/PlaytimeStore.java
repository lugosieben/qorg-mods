package qorg.playtimeenhanced.tracking;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import qorg.qommons.config.storage.JsonConfigStorage;
import qorg.qommons.world.WorldIdentity;

public final class PlaytimeStore {
	private static final String FILE_ID = "playtime-enhanced-data";

	private long instanceTotalSeconds;
	private long instanceInGameSeconds;
	private final Map<String, Entry> worlds = new LinkedHashMap<>();

	public record Entry(long seconds) {
	}

	public synchronized long instanceTotalSeconds() {
		return instanceTotalSeconds;
	}

	public synchronized long instanceInGameSeconds() {
		return instanceInGameSeconds;
	}

	public synchronized void addInstanceSeconds(long seconds) {
		instanceTotalSeconds += seconds;
	}

	public synchronized void addInGameSeconds(WorldIdentity identity, long seconds) {
		instanceInGameSeconds += seconds;
		worlds.compute(identity.key(), (_, existing) -> new Entry(
				(existing == null ? 0 : existing.seconds()) + seconds));
	}

	public synchronized Entry worldEntry(String key) {
		return worlds.get(key);
	}

	public synchronized void load() {
		JsonObject object = JsonConfigStorage.load(JsonConfigStorage.pathFor(FILE_ID));
		try {
			instanceTotalSeconds = object.has("instanceTotalSeconds") ? Math.max(0, object.get("instanceTotalSeconds").getAsLong()) : 0;
			instanceInGameSeconds = object.has("instanceInGameSeconds") ? Math.max(0, object.get("instanceInGameSeconds").getAsLong()) : 0;
			worlds.clear();
			if (object.has("worlds") && object.get("worlds").isJsonObject()) {
				for (Map.Entry<String, JsonElement> world : object.getAsJsonObject("worlds").entrySet()) {
					long seconds;
					JsonElement value = world.getValue();
					if (value.isJsonObject()) {
						JsonObject entry = value.getAsJsonObject();
						seconds = entry.has("seconds") ? Math.max(0, entry.get("seconds").getAsLong()) : 0;
					} else if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) {
						seconds = Math.max(0, value.getAsLong());
					} else {
						continue;
					}
					worlds.put(world.getKey(), new Entry(seconds));
				}
			}
		} catch (RuntimeException exception) {
			throw new IllegalStateException("Could not read playtime data", exception);
		}
	}

	public synchronized void save() {
		JsonObject object = new JsonObject();
		object.addProperty("instanceTotalSeconds", instanceTotalSeconds);
		object.addProperty("instanceInGameSeconds", instanceInGameSeconds);
		JsonObject worldObject = new JsonObject();
		for (Map.Entry<String, Entry> world : worlds.entrySet()) {
			JsonObject entry = new JsonObject();
			entry.addProperty("seconds", world.getValue().seconds());
			worldObject.add(world.getKey(), entry);
		}
		object.add("worlds", worldObject);
		JsonConfigStorage.save(JsonConfigStorage.pathFor(FILE_ID), object);
	}
}
