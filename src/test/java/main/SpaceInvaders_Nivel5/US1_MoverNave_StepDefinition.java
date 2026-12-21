package main.SpaceInvaders_Nivel5;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import SpaceInvaders_Nivel3.space_invaders.sprites.Player;
import java.awt.event.KeyEvent;
import SpaceInvaders_Nivel3.main.Commons;


import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;
public class US1_MoverNave_StepDefinition {
    private Player player;
    private int xInicial;
    private Component dummyComponent = new Component() {};

    @Given("la nave espacial inicializada en el tablero")
    public void la_nave_espacial_inicializada_en_el_tablero() {
        player = new Player();
        assertNotNull(player);
        xInicial = player.getX();
    }
    @Given("la nave espacial en una posición central del tablero")
    public void la_nave_espacial_en_una_posicion_central_del_tablero() {
        player = new Player();
        player.setX(150); // Posición intermedia en el tablero
        xInicial = player.getX();
    }
    @Given("la nave espacial posicionada en el límite izquierdo del tablero")
    public void la_nave_espacial_posicionada_en_el_limite_izquierdo_del_tablero() {
        player = new Player();
        player.setX(Commons.BORDER_LEFT);
        xInicial = player.getX();
    }
    @Given("la nave espacial posicionada en el límite derecho del tablero")
    public void la_nave_espacial_posicionada_en_el_limite_derecho_del_tablero() {
        player = new Player();
        int limiteDerecho = Commons.BOARD_WIDTH - Commons.BORDER_RIGHT - Commons.PLAYER_WIDTH;
        player.setX(limiteDerecho);
        xInicial = player.getX();
    }

    @When("el jugador pulsa la tecla {string}")
    public void el_jugador_pulsa_la_tecla(String tecla) {
        int keyCode = tecla.equals("VK_RIGHT") ? KeyEvent.VK_RIGHT : KeyEvent.VK_LEFT;
        KeyEvent event = new KeyEvent(dummyComponent, KeyEvent.KEY_PRESSED, System.currentTimeMillis(), 0, keyCode, KeyEvent.CHAR_UNDEFINED);
        player.keyPressed(event);
        player.act(); // Ejecuta el desplazamiento horizontal de la nave
    }

    @Then("la coordenada X de la nave aumenta respecto a su posición actual")
    public void la_coordenada_x_de_la_nave_aumenta_respecto_a_su_posicion_actual() {
        assertTrue(player.getX() > xInicial);
    }

    @Then("la coordenada X de la nave disminuye respecto a su posición actual")
    public void la_coordenada_x_de_la_nave_disminuye_respecto_a_su_posicion_actual() {
        assertTrue(player.getX() < xInicial);
    }

    @Then("la nave mantiene su posición X en el borde izquierdo sin salir del tablero")
    public void la_nave_mantiene_su_posicion_x_en_el_borde_izquierdo() {
        assertEquals(xInicial, player.getX());
    }
    @Then("la nave mantiene su posición X en el borde derecho sin salir del tablero")
    public void la_nave_mantiene_su_posicion_x_en_el_borde_derecho() {
        assertEquals(xInicial, player.getX());
    }

}



