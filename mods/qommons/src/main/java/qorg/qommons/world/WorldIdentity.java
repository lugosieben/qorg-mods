package qorg.qommons.world;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.level.storage.LevelResource;

public record WorldIdentity(String key, boolean local) {
	public static WorldIdentity current(Minecraft minecraft) {
		if (minecraft.level == null) return null;
		IntegratedServer integratedServer = minecraft.getSingleplayerServer();
		if (integratedServer != null) {
			String folderName = integratedServer.getWorldPath(LevelResource.LEVEL_DATA_FILE).getParent().getFileName().toString();
			return new WorldIdentity("local/" + folderName, true);
		}
		ServerData server = minecraft.getCurrentServer();
		if (server != null) {
			return new WorldIdentity("server/" + server.ip, false);
		}
		return new WorldIdentity("server/unknown", false);
	}
}
