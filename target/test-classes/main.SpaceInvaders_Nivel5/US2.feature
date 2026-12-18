Feature: Disparo a los alienigenas
  Descripcion:
  Como jugador de Space Invaders
  Quiero disparar a un alienigena
  Para destruirlo y reducir el numero necesario para ganar la partida

  Conversacion:
  Para disparar, el jugador utiliza la tecla VK_SPACE.
  El disparo se inicializará con coordenadas X la suma del valor H_SPACE a la coordenada X del player, e Y la resta del valor V_SPACE a la coordenada Y del player

  Criterios
  CA1:  Dado el juego en ejecución
  Cuando el jugador pulsa la tecla VK_SPACE
  Entonces se inicializa un disparo
  CA2:  Dado un disparo inicializado
  Cuando el jugador pulsa la tecla VK_SPACE
  Entonces no se crea otro disparo

  Rule: Restriccion de 1 disparo activo a la vez

    Scenario: Juego sin disparo inicializado
      Given un board sin disparo inicializado
      When pulso la tecla VK_SPACE
      Then se inicializa un disparo con coordenadas x = "H_SPACE" + X del player, y = Y del player - "V_SPACE"

    Scenario: Juego con disparo inicializado
      Given un board con disparo inicializado en x = 50, y = 80
      When pulso la tecla VK_SPACE
      Then no se crea el disparo con coordenadas x = "H_SPACE" + X del player, y = Y del player - "V_SPACE"