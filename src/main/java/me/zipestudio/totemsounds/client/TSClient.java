package me.zipestudio.totemsounds.client;

import org.slf4j.*;

import net.fabricmc.api.ClientModInitializer;

import me.zipestudio.totemsounds.TSServer;

public class TSClient implements ClientModInitializer {

	public static Logger LOGGER = LoggerFactory.getLogger(TSServer.MOD_NAME + "/Client");

	@Override
	public void onInitializeClient() {
		LOGGER.info("{} Client Initialized", TSServer.MOD_NAME);
	}

}
