package SpaceInvaders_Nivel4;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

public class LoggerSingleton {
    private static LoggerSingleton instance = null;

    private final Logger logger;

    private LoggerSingleton(){
        try {
            logger = Logger.getLogger(LoggerSingleton.class.getName());
            FileHandler fileHandler = new FileHandler("logs.xml");
            logger.addHandler(fileHandler);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public LoggerSingleton getLoggerSingleton(){
        if (instance == null){
            instance = new LoggerSingleton();
        }
        return instance;
    }

    public Logger getLogger() {
        return logger;
    }
}
