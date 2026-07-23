package log4jExamples;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4jXMLConfigurator
{
        private static final Logger logger =
                LogManager.getLogger(Log4jXMLConfigurator.class);

        public static void main(String[] args) {

            logger.debug("Debug");

            logger.info("Info");

            logger.warn("Warn");

            logger.error("Error");

            logger.fatal("Fatal");

        }

    }

