Feature: Movimiento de la nave del jugador
  Descripcion:
  Como jugador de Space Invaders
  Quiero mover la nave espacial a la izquierda y a la derecha
  Para desplazarme por la pantalla y esquivar o disparar a los alienígenas

  Conversacion:
  Para mover la nave espacial el jugador utiliza las teclas de dirección.
  La nave únicamente puede desplazarse en el eje horizontal y está restringida por los bordes laterales del tablero,
  de modo que al alcanzar los límites izquierdo o derecho se quedará quieta.

  Criterios
  CA1: Dado el juego en ejecución
  Cuando el jugador pulsa la tecla de dirección derecha
  Entonces la nave incrementa su posición en el eje X
  CA2: Dado el juego en ejecución
  Cuando el jugador pulsa la tecla de dirección izquierda
  Entonces la nave disminuye su posición en el eje X
  CA3: Dado el juego en ejecución
  Cuando la nave alcanza el borde izquierdo o derecho del tablero
  Entonces la nave se detiene y no sobrepasa los límites del tablero

  Rule: Desplazamiento permitido

    Scenario: Mover la nave hacia la derecha
      Given la nave espacial inicializada en el tablero
      When el jugador pulsa la tecla "VK_RIGHT"
      Then la coordenada X de la nave aumenta respecto a su posición inicial

    Scenario: Mover la nave hacia la izquierda
      Given la nave espacial en una posición central del tablero
      When el jugador pulsa la tecla "VK_LEFT"
      Then la coordenada X de la nave disminuye respecto a su posición inicial

  Rule: Restricción de límites del tablero

    Scenario: Bloqueo en el borde izquierdo
      Given la nave espacial posicionada en el límite izquierdo del tablero
      When el jugador pulsa la tecla "VK_LEFT"
      Then la nave mantiene su posición X en el borde izquierdo sin salir del tablero

    Scenario: Bloqueo en el borde derecho
      Given la nave espacial posicionada en el límite derecho del tablero
      When el jugador pulsa la tecla "VK_RIGHT"
      Then la nave mantiene su posición X en el borde derecho sin salir del tablero