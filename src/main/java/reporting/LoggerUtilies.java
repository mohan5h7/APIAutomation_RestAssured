package reporting;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtilies {

    private static final Logger logger = LogManager.getLogger(LoggerUtilies.class);

    private LoggerUtilies() 
    {
    }

    public static void info(String message) 
    {
        logger.info(message);
    }

    public static void error(String message) 
    {
        logger.error(message);
    }

    public static void warn(String message)
    {
        logger.warn(message);
    }
}