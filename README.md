# Sol Eclipsado

Sol Eclipsado es un mini proyecto desarrollado en JavaFX bajo arquitectura MVC (Modelo, Vista y Controlador). El sistema implementa un juego de adivinanza de palabras con interfaz grafica construida en FXML y CSS, validacion de entrada, sistema de ayudas, control de errores y una representacion visual progresiva del eclipse del sol.

## Autores

- Daniel Vallejo
- Kevin Munoz

## Descripcion

El juego inicia con una pantalla donde se ingresa una palabra secreta. A partir de ella, el sistema genera dinamicamente una casilla por cada letra y permite al jugador intentar descubrir la palabra. Cada error eclipsa progresivamente el sol, mientras que las ayudas revelan letras de forma limitada.

## Metodologia

El proyecto fue desarrollado siguiendo un enfoque incremental a partir de historias de usuario. Para ello, se organizaron las responsabilidades del sistema mediante arquitectura MVC:

- **Modelo**: contiene la logica del juego, validaciones principales, conteo de errores, ayudas y condiciones de victoria o derrota.
- **Vista**: define la interfaz grafica mediante archivos FXML y estilos CSS.
- **Controlador**: gestiona la interaccion entre el usuario, la vista y el modelo.

## Funcionalidades principales

- ingreso de palabra secreta
- validacion de longitud entre 6 y 12 letras
- restriccion a letras del alfabeto espanol
- soporte para n y vocales con tilde
- equivalencia entre vocales con tilde y sin tilde
- generacion dinamica de casillas
- una letra por casilla
- maximo de 5 errores
- maximo de 3 ayudas
- eclipse visual progresivo
- ventana modal de instrucciones
- organizacion MVC

## Tecnologias utilizadas

- Java
- JavaFX
- FXML
- CSS
- Maven
- Amazon Corretto 17
- Visual Studio Code

## Ejecucion

```bash
mvn javafx:run