# BattleSalvo: Object-Oriented Battleship

A Java version of BattleSalvo, a Battleship variant where each player fires one shot per ship they still have afloat. You can play against an AI in the console, or connect the AI to a game server over a socket. Built for CS 3500 (Object-Oriented Design) at Northeastern University with [@meredithscott131](https://github.com/meredithscott131).

## Overview

- **Architecture:** Model-View-Controller. The controllers run the game loop, the model holds the boards, ships and players, and the view renders everything to the console.
- **Gameplay:** Boards can be 6 to 15 cells high and wide. Each fleet is made of Carriers (6), Battleships (5), Destroyers (4) and Submarines (3). Each turn a player gets one shot per surviving ship, up to the number of cells left to shoot on the opponent's board.
- **AI Player:** Places ships randomly, both horizontally and vertically, and fires at coordinates it hasn't shot before.
- **Server Play:** `ProxyController` talks to the game server with JSON messages (`join`, `setup`, `take-shots`, `report-damage`, `successful-hits`, `end-game`), using Jackson to serialize and deserialize them.
- **Testing:** JUnit 5 tests for the model, view and controllers, plus a mock socket (`Mocket`) for testing server communication. JaCoCo measures coverage, and Checkstyle enforces the course style guide.

## Files

| Path | Description |
| --- | --- |
| `src/main/java/cs3500/pa04/Driver.java` | Entry point: console mode or server mode |
| `src/main/java/cs3500/pa04/client/controller/` | Console and server (proxy) controllers |
| `src/main/java/cs3500/pa04/client/model/` | Boards, ships, coordinates, and the user and AI players |
| `src/main/java/cs3500/pa04/client/view/` | Console output |
| `src/main/java/cs3500/pa04/json/` | JSON message and object records for the server protocol |
| `src/test/` | Unit tests |
| `Server.jar` | Local game server for testing server mode |
| `UML.png` | UML class diagram |
| `ChangeLog.md` | Design changes from Part 1 |

## How to Run

You need Java 17. Build the app first:

```bash
./gradlew installDist
```

Play against the AI in the console:

```bash
build/install/pa04/bin/pa04
```

Have the AI play on a server. Start `Server.jar` in another terminal, then pass its host and port:

```bash
java -jar Server.jar
build/install/pa04/bin/pa04 localhost <port>
```

Run the tests, coverage and style checks:

```bash
./gradlew build
```

Reports are written to `build/reports/`.

## UML

![UML Diagram](UML.png)

## Tools

Java 17, Gradle, Jackson, JUnit 5, Mockito, JaCoCo, Checkstyle
