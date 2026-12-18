package main.SpaceInvaders_Nivel5;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import space_invaders.sprites.Alien;
import space_invaders.sprites.Player;
import main.Board;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import java.awt.*;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class US3_StepDefinition {
    private Board board;
    private Player player;
    private Alien.Bomb bomb;


    @Given("un board con el jugador en coordenadas x = {int}, y = {int}")
    public void un_board_con_el_jugador_en_coordenadas(int x, int y) {
        board = new Board();
        player = board.getPlayer();
        player.setX(x);
        player.setY(y);
    }

    @And("una bomba activa en coordenadas que colisionan con el área del jugador")
    public void una_bomba_activa_en_coordenadas_que_colisionan_con_el_area_del_jugador() {
        // Obtenemos la bomba del primer alien (o creamos una según cómo lo exponga tu Board)
        Alien alien = board.getAliens().get(0);
        bomb = alien.getBomb();
        bomb.setDestroyed(false);
        // La posicionamos exactamente en la posición actual del jugador para forzar la colisión
        bomb.setX(player.getX());
        bomb.setY(player.getY());
    }

    @When("se ejecuta un update del juego")
    public void se_ejecuta_un_ciclo_de_actualizacion_del_juego_update() throws Exception {
        Method updateMethod = Board.class.getDeclaredMethod("update");
        updateMethod.setAccessible(true);
        updateMethod.invoke(board);
    }

    @Then("el jugador queda eliminado")
    public void el_jugador_queda_eliminado_dying_es_true_no_visible() {
        assertTrue(player.isDying() || !player.isVisible(),
                "El jugador debería estar muriendo o no visible tras el impacto de la bomba");
    }

    @And("la bomba queda destruida")
    public void la_bomba_queda_destruida_destroyed_es_true() {
        assertTrue(bomb.isDestroyed(),
                "La bomba debería marcarse como destruida tras impactar con el jugador");
    }

}

