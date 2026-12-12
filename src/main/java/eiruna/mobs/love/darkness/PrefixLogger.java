package eiruna.mobs.love.darkness;

import org.slf4j.Logger;

public class PrefixLogger
{
    private final Logger logger;
    private final String prefix;
    private boolean logDebugAsInfo;

    public PrefixLogger(Logger logger, String prefix){
        this.logger = logger;
        this.prefix = prefix;
    }

    public void logDebugAsInfo() {
        this.logDebugAsInfo = true;
    }
	
	public void info(String message, Object... arguments){
		logger.info(prefix + message, arguments);
	}

    public void debug(String message, Object... arguments){
        if(logDebugAsInfo) {
            logger.info(prefix + message, arguments);
        }
		else {
            logger.debug(prefix + message, arguments);
        }
	}

    public void warn(String message, Object... arguments){
		logger.warn(prefix + message, arguments);
	}
}
