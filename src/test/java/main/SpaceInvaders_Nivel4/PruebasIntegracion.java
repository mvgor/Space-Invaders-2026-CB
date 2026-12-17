package main.SpaceInvaders_Nivel4;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.*;

public class PruebasIntegracion {

    private static final Logger logger = Logger.getLogger(PruebasIntegracion.class.getName());

    public void mmPaths_update(){
        FileHandler fileHandler = null;
        try {

            logger.setLevel(Level.ALL);

            logger.addHandler(fileHandler);

            logger.

            //Llamar update()


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void mmPaths_gameInit(){


    }
}
