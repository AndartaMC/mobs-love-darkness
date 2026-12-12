package eiruna.mobs.love.darkness;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import org.slf4j.LoggerFactory;

public class MobsLoveDarkness implements ModInitializer {
	public static final String MOD_ID = "mobs-love-darkness";
	public static int reportingCooldown = 0;

	public static final PrefixLogger LOGGER = new PrefixLogger(
			LoggerFactory.getLogger(MOD_ID),
			"[Mobs Love Darkness] "
	);

	@Override
	public void onInitialize() {
		LOGGER.debug("Hello from " + MOD_ID + ".");
		LOGGER.debug("Initializing config file.");
		LightSourceDestroyerConfig config = LightSourceDestroyerConfig.load();
		if(config.EnableDebugLogs) {
			LOGGER.logDebugAsInfo();
			LOGGER.debug("Debug logs enabled for " + MOD_ID + ".");
		}
		LOGGER.debug("Configs loaded. Registering mob events.");
		ModEntityEvents.register(config);
		LOGGER.info("Initialization completed.");

		reportingCooldown = 20 * 60;
		ServerTickEvents.START_SERVER_TICK.register(server -> {
			reportingCooldown--;
			if(reportingCooldown <= 0){
				reportingCooldown = 20 * 60;
				GlobalStatistics.log();
			}
		});
	}
}

