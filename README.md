# Java Board Game Engine

A Java implementation of a simple board-game engine supporting Chess and Draughts.

The project focuses on object-oriented design, reusable game logic, movement validation, board representation, file I/O, testing, and basic CI setup.

## Technologies

* Java 21
* Maven
* JUnit
* AssertJ
* Checkstyle
* GitLab CI
* Gson

## Features

* Generic board-game model
* Chess and Draughts implementations
* Board representation with coordinate-based positions
* Piece model with color, type, ID, and movement rules
* Strategy-based movement logic
* Turn handling and basic game-state tracking
* Pawn/man promotion
* Unicode board output
* File import/export of game state
* Custom exceptions for invalid moves and input
* Tournament history with stored board states
* Automated tests
* CI pipeline for build and style checks

## Architecture

The project is built around a shared game model.

Main components:

* `Game` – common abstraction for board games
* `Chess` – chess-specific setup and behavior
* `Draughts` – draughts-specific setup and behavior
* `Board` – square board representation
* `Piece` – game piece with movement strategies
* `Position` – board coordinates
* `Player` – player identity and color
* `Tournament` – history of played games

Movement logic is separated into strategy classes such as:

* `Straight`
* `Diagonal`
* `Knight`
* `Pawn`
* `Jump`

This keeps the piece model simpler and makes the movement rules easier to extend.

## Design Patterns

The project uses several basic design patterns:

* **Strategy** for piece movement
* **Builder** for configurable game creation
* **Prototype** for copying board and piece state

## Running the Project

Requirements:

* Java 21
* Maven

Build the project:

```bash
mvn clean install
```

Run tests:

```bash
mvn test
```

Run build with Checkstyle:

```bash
mvn clean install -Dcheckstyle.fail=true
```

## Example

Example move input:

```text
e2 e4
```

The demo application prints the board in the terminal using Unicode symbols.

## Limitations

This is an academic project focused on OOP design and rule modeling.

It does not implement all advanced chess rules such as castling, en passant, full check/checkmate detection, draw rules, or AI move search.

## What I Practiced

* Java OOP design
* working with interfaces, abstract classes, records, and enums
* reusable movement logic
* custom exceptions
* file input/output
* Maven project structure
* automated testing
* Checkstyle
* GitLab CI
