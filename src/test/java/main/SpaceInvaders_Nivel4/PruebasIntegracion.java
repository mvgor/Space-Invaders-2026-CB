package main.SpaceInvaders_Nivel4;
import SpaceInvaders_Nivel3.main.Board;
import org.junit.Test;
import SpaceInvaders_Nivel3.space_invaders.sprites.Shot;

import javax.swing.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class PruebasIntegracion {

    @Test
    public void mmPaths_update() throws Exception {
        Board board = new Board();

        // detener el timer que arrancó el constructor
        Field f = Board.class.getDeclaredField("timer");
        f.setAccessible(true);
        Timer timer = (Timer) f.get(board);
        timer.stop();

        Method metodo = Board.class.getDeclaredMethod("update");
        metodo.setAccessible(true);
        metodo.invoke(board);
    }

    @Test
    public void mmPaths_gameInit() throws Exception{
        Board board = new Board();
    }

    @Test
    public void mmPaths_shot() {
        Shot shot = new Shot(179, 280);
    }
}
