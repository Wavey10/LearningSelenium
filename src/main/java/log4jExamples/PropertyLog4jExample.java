package log4jExamples;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class PropertyLog4jExample
{

    static Logger logger = LogManager.getLogger(PropertyLog4jExample.class);

    public static void main(String[] args) {

        //Configurator.reconfigure("log4j2.properties");
        logger.debug("This is a debug message");
        logger.info("This is a info message");
        logger.warn("This is a warning message");
        logger.error("This is a error message");
        logger.fatal("This is a fatal message");
    }
}
