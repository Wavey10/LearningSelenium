package log4jExamples;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.Configurator;

public class BasicConfiguratorExample
{

    static Logger logger= LogManager.getLogger("BasicConfiguratorExample.class");

    public static void main(String[] args) {

        Configurator.setRootLevel(Level.DEBUG); // without this line,it will take the default threshold at error level..below that are ignored
        logger.debug("This is a debug message");
        logger.info("This is a info message");
        logger.warn("This is a warning message");
        logger.error("This is a error message");
        logger.fatal("This is a fatal message");

    }
}
