# Ajedrez en Java (JavaFX)

Juego de ajedrez de escritorio para dos jugadores en la misma computadora, hecho con Java y JavaFX. Se juega con el mouse y sigue las reglas clásicas del ajedrez.

![Captura del juego](docs/captura.png)

## Características

- Tablero visual 8x8 con las 32 piezas; empiezan las blancas y los turnos se alternan.
- Al hacer clic en una pieza se resaltan las casillas a las que puede moverse.
- Reglas completas: jaque, jaque mate, enroque, captura al paso y coronación del peón.
- Detección de tablas y rey ahogado.
- Al terminar la partida se muestra el resultado y se puede jugar de nuevo.
- Funciona sin conexión: no usa base de datos ni servicios en la nube.

## Tecnologías

- Java 25
- JavaFX 25
- Maven
- JUnit (pruebas de las reglas)

## Cómo ejecutarlo

Requisitos: tener instalado el JDK 25 y Maven, con la variable `JAVA_HOME` configurada.

```
git clone https://github.com/TU-USUARIO/chess.git
cd chess
mvn javafx:run
```

## Estructura del proyecto

El proyecto usa el patrón MVC y la lógica del juego no depende de JavaFX.

```
src/main/java/com/chess/
├── App.java            // arranque de la aplicación
├── modelo/             // tablero, piezas y reglas del juego
│   └── piezas/         // Peon, Torre, Caballo, Alfil, Dama, Rey
├── controlador/        // recibe los clics y conecta vista y modelo
└── vista/              // interfaz gráfica con JavaFX
```

La documentación de requisitos y el diagrama UML están en la carpeta [`docs/`](docs/).

## Posibles mejoras

- Reloj de ajedrez.

## Autores

- Elyel
- [Nombre de tu compañero]
