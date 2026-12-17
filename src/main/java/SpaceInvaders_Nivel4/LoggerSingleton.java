package SpaceInvaders_Nivel4;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

public class LoggerSingleton {
    private static LoggerSingleton instance = null;
    private FileHandler fileHandler;

    private final Logger logger;

    private LoggerSingleton(){
        logger = Logger.getLogger(LoggerSingleton.class.getName());
    }

    public static LoggerSingleton getLoggerSingleton(){
        if (instance == null){
            instance = new LoggerSingleton();
        }
        return instance;
    }

    public Logger getLogger() {
        return this.logger;
    }

    public void setHandler(String fichero){
        FileHandler fileHandler = null;
        try {
            fileHandler = new FileHandler(fichero);
            if(this.fileHandler != null){
                logger.removeHandler(this.fileHandler);
            }
            logger.addHandler(fileHandler);
            this.fileHandler= fileHandler;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void closeHandler(){
        this.fileHandler.close();
    }
}
