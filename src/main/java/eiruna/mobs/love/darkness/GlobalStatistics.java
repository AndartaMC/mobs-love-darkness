package eiruna.mobs.love.darkness;

public class GlobalStatistics {
    private static int mobsThatReceivedGoal = 0;
    private static int lightSourcesBroken = 0;
    private static int unbreakableLightSourcesEncountered = 0;
    private static int cancelledBreaking = 0;
    private static int attemptedBreaking = 0;
    private static int attemptsThatTookTooLong = 0;
    private static int startedTargeting = 0;
    private static int noLineOfSight = 0;

    public static void mobReceivedGoal() {
        mobsThatReceivedGoal++;
    }

    public static void lightSourceBroken() {
        lightSourcesBroken++;
    }

    public static void unbreakableLightSourceEncountered() {
        unbreakableLightSourcesEncountered++;
    }

    public static void cancelledBreaking() {
        cancelledBreaking++;
    }

    public static void attemptingToBreak() {
        attemptedBreaking++;
    }

    public static void tookTooLong() {
        attemptsThatTookTooLong++;
    }

    public static void startTargeting() {
        startedTargeting++;
    }

    public static void cancelledBecauseOfLineOfSight() {
        noLineOfSight++;
    }

    public static void log() {
        if(nothingToReport()) {
            return;
        }
        MobsLoveDarkness.LOGGER.info("During the last 60 seconds ({} ticks):", 20 * 60);
        if(mobsThatReceivedGoal == 1){
            MobsLoveDarkness.LOGGER.info("{} mob received the light source targeting goal", mobsThatReceivedGoal);
        }
        else if(mobsThatReceivedGoal > 1) {
            MobsLoveDarkness.LOGGER.info("{} mobs received the light source targeting goal", mobsThatReceivedGoal);
        }
        if(startedTargeting > 0) {
            if(startedTargeting == 1) {
                MobsLoveDarkness.LOGGER.info("{} attempt was made to destroy a light source", startedTargeting);
            }
            else {
                MobsLoveDarkness.LOGGER.info("{} attempts were made to destroy light sources", startedTargeting);
            }
            if(lightSourcesBroken == 1) {
                MobsLoveDarkness.LOGGER.info("{} light source was broken", lightSourcesBroken);
            }
            else if(lightSourcesBroken > 1) {
                MobsLoveDarkness.LOGGER.info("{} light sources were broken", lightSourcesBroken);
            }
            if(noLineOfSight == 1) {
                MobsLoveDarkness.LOGGER.info("{} attempt was cancelled because the mob didn't have line of sight to the target", noLineOfSight);
            }
            else if(noLineOfSight > 1) {
                MobsLoveDarkness.LOGGER.info("{} attempts were cancelled because the mob didn't have line of sight to the target", noLineOfSight);
            }
        }
        if(attemptsThatTookTooLong > 0 || unbreakableLightSourcesEncountered > 0 || cancelledBreaking > 0) {
            if(attemptedBreaking == 1) {
                MobsLoveDarkness.LOGGER.info("{} mob was able to reach a light source", attemptedBreaking);
            }
            else if(attemptedBreaking > 1) {
                MobsLoveDarkness.LOGGER.info("{} mobs were able to reach a light source", attemptedBreaking);
            }
            if(attemptsThatTookTooLong == 1) {
                MobsLoveDarkness.LOGGER.info("{} attempt took too long", attemptsThatTookTooLong);
            }
            else if(attemptsThatTookTooLong > 1) {
                MobsLoveDarkness.LOGGER.info("{} attempts took too long", attemptsThatTookTooLong);
            }
            if(unbreakableLightSourcesEncountered == 1) {
                MobsLoveDarkness.LOGGER.info("{} target was unbreakable", unbreakableLightSourcesEncountered);
            }
            else if(unbreakableLightSourcesEncountered > 1) {
                MobsLoveDarkness.LOGGER.info("{} targets were unbreakable", unbreakableLightSourcesEncountered);
            }
            if(cancelledBreaking == 1) {
                MobsLoveDarkness.LOGGER.info("{} attempt was interrupted", cancelledBreaking);
            }
            else if (cancelledBreaking > 1) {
                MobsLoveDarkness.LOGGER.info("{} attempts were interrupted", cancelledBreaking);
            }
        }

        MobsLoveDarkness.LOGGER.info("Resetting statistics.");
        mobsThatReceivedGoal = 0;
        lightSourcesBroken = 0;
        unbreakableLightSourcesEncountered = 0;
        cancelledBreaking = 0;
        attemptedBreaking = 0;
        attemptsThatTookTooLong = 0;
        startedTargeting = 0;
        noLineOfSight = 0;
    }

    private static boolean nothingToReport() {
        return
            mobsThatReceivedGoal == 0 &&
            lightSourcesBroken == 0 &&
            unbreakableLightSourcesEncountered == 0 &&
            cancelledBreaking == 0 &&
            attemptedBreaking == 0 &&
            attemptsThatTookTooLong == 0 &&
            startedTargeting == 0 &&
            noLineOfSight == 0;
    }
}
