package me.zipestudio.totemsounds.client;

import me.zipestudio.totemsounds.TSServer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;

public class TotemSoundManager {

    public static Identifier register(String name) {

        String key = name.toLowerCase();
        if (!key.matches("[a-zA-Z0-9_]+")) {
            return null;
        }

        Identifier id = TSServer.id(key);
        if (MinecraftClient.getInstance().getSoundManager().get(id) == null) {
            return null;
        }

        return id;
    }

}