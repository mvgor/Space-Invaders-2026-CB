package main.SpaceInvaders_Nivel5;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import SpaceInvaders_Nivel3.main.Board;

import SpaceInvaders_Nivel3.space_invaders.sprites.Player;
import SpaceInvaders_Nivel3.space_invaders.sprites.Shot;
import SpaceInvaders_Nivel3.space_invaders.sprites.Sprite;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class US2_Disparar_StepDefinition {
    private Board board;
    private Component dummyComponent = new Component() {};

    @Given("un board sin disparo inicializado")
    public void board_sin_disparo_inicializado() throws Exception {
        board = new Board();
        Shot shot = board.getShot();

        Field visibleField = Sprite.class.getDeclaredField("visible");
        visibleField.setAccessible(true);
        visibleField.set(shot, false);
    }

    @Given("un board con disparo inicializado en x = {int}, y = {int}")
    public void board_con_disparo_inicializado(int x, int y) throws Exception {
        board = new Board();
        Shot shot = board.getShot();

        shot.setX(x);
        shot.setY(y);

        Field visibleField = Sprite.class.getDeclaredField("visible");
        visibleField.setAccessible(true);
        visibleField.set(shot, true);
    }

    @When("pulso la tecla VK_SPACE")
    public void pulsa_la_tecla_space() throws Exception {
        int keyCode = KeyEvent.VK_SPACE;
        KeyEvent event = new KeyEvent(dummyComponent, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, keyCode, KeyEvent.CHAR_UNDEFINED);

        Class<?> tAdapter = Class.forName("SpaceInvaders_Nivel3.main.Board$TAdapter");
        Constructor<?> ctor = tAdapter.getDeclaredConstructor(Board.class);
        ctor.setAccessible(true);
        Object objTAdapter = ctor.newInstance(board);

        Method metodo = tAdapter.getDeclaredMethod("keyPressed", KeyEvent.class);
        metodo.setAccessible(true);
        metodo.invoke(objTAdapter, event);
    }

    @Then("se inicializa un disparo con coordenadas x = {string} + X del player, y = Y del player - {string}")
    public void inicializa_disparo_con_coordenadas(String hSpace, String vSpace) throws Exception {
        Field h = Shot.class.getDeclaredField(hSpace);
        h.setAccessible(true);

        Field v = Shot.class.getDeclaredField(vSpace);
        v.setAccessible(true);

        Shot shot = board.getShot();
        Player player = board.getPlayer();

        assertEquals(player.getX() + (int) h.get(shot), shot.getX());
        assertEquals(player.getY() - (int) v.get(shot), shot.getY());
    }

    @Then("no se crea el disparo con coordenadas x = {string} + X del player, y = Y del player - {string}")
    public void no_se_crea_el_disparo_con_coordenadas(String hSpace, String vSpace) throws Exception {
        Field h = Shot.class.getDeclaredField(hSpace);
        h.setAccessible(true);

        Field v = Shot.class.getDeclaredField(vSpace);
        v.setAccessible(true);

        Shot shot = board.getShot();
        Player player = board.getPlayer();

        assertNotEquals(player.getX() + (int) h.get(shot), shot.getX());
        assertNotEquals(player.getY() - (int) v.get(shot), shot.getY());
    }


}
