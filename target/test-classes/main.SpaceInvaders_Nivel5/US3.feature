Feature: Eliminación del jugador por una bomba alienígena
  Descripcion:
  Como jugador de Space Invaders
  Quiero que mi nave sea destruida al entrar en contacto con una bomba de un alienígena
  Para que el juego refleje la muerte de esta mismo al no haber esquivado el/los ataques enemigos

  Conversacion:
  Cuando una bomba lanzada por un alienígena colisiona con la nave del jugador,
  el jugador pasa a estado destruido y la partida termina.

  Criterios
  CA1: Dado el juego en ejecución con el jugador activo y una bomba en pantalla
  Cuando la bomba entra en contacto con la nave del jugador
  Entonces el jugador es marcado como eliminado y la bomba se desaparece

  CA2: Dado que el jugador ha sido impactado por una bomba
  Cuando finaliza de actualizar el juego
  Entonces el estado del jugador pasa a Game Over!

  Rule: Colision entre la nave del jugador y una bomba alienígena

    Scenario: Bomba impacta con la nave del jugador
      Given un board con el jugador en coordenadas x = 179, y = 280
      And una bomba activa en coordenadas que colisionan con el área del jugador
      When se ejecuta un update del juego
      Then el jugador queda eliminado
      And la bomba queda destruida

    Scenario: La partida termina tras ser eliminado el jugador
      Given un board donde el jugador acaba de ser eliminado por una bomba
      When finaliza la actualización del estado del tablero
      Then el estado del juego pasa a inGame = "false" con mensaje = "Game Over"