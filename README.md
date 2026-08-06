# Jackaroo

A digital adaptation of **Jackaroo**, a Levantine board game that blends a Sorry!/Aggravation-style marble race with a standard deck of playing cards. Built in Java as a university project, the game progressed through several milestones — from a console-only engine to a full JavaFX desktop application with a CPU opponent, sound effects, and card-driven special moves.

[![Watch Demo](https://github.com/user-attachments/assets/a5630b62-261a-43b2-a41c-6e2f1f8e64d8)](https://youtu.be/hSDmtQ0woH0)

## About the Game

Each player controls four marbles that must travel from their base, around the shared board, and into their private safe zone. Instead of dice, movement is driven by a deck of playing cards, and several cards trigger special actions beyond simple movement:

| Card | Effect |
|------|--------|
| Ace / King | Field a new marble from base, or move a marble on the board (13 spaces for King) |
| Four | Move a marble **backward** 4 spaces |
| Five, Six, Eight, Nine, Ten, Queen | Move a marble forward by its face value |
| Seven | Move one marble 7 spaces, or **split** the move across two of your marbles |
| Jack | **Swap** positions with an opponent's marble |
| Burner (wild) | Send an opponent's marble back to their base |
| Saver (wild) | Send one of your own marbles into your safe zone |

Play rotates between a human player and a CPU opponent, with turn logic, illegal-move validation, and win detection handled by the game engine.

## Project Structure

This repository preserves the full development history of the project as separate Eclipse workspace exports:

```
JackarooProject/
├── Board.png, Cards.csv, jackaroo.cards/, jackaroo.marbles/,   # shared game assets
│   jackaroo.player.icons/, jackaroo.sound.effects/
├── JackarooV4/                  # Maven/JavaFX rewrite scaffold (in progress)
└── Milestone03/
    ├── JackarooM2Solution/      # Reference solution for the Milestone 2 engine
    ├── JackarooV1/              # Console-only game engine (no GUI)
    ├── JackarooV2/              # First JavaFX GUI on top of the engine
    └── JackarooV3/              # Most complete version: start screen, game screen,
                                  # split-move dialog, CPU player, sound effects

jackaroo.project.files/          # Milestone 2 deliverables and assignment PDFs
```

The engine (shared across versions) is organized as:

- `engine/` — `Game`, `GameManager`, and `board/` (`Board`, `BoardManager`, `Cell`, `SafeZone`) drive turn order, movement, and rules
- `model/` — `Player`, `CPU`, `Marble`, `Colour`, and `card/` (standard suits + wild `Burner`/`Saver` cards)
- `exception/` — game-specific exceptions for illegal moves, swaps, discards, and selections
- `application/` (V2/V3) — JavaFX controllers and FXML views (`StartScreenController`, `GameScreenController`, `AlertBox`, `SplitDialog`)

## Tech Stack

- **Java 8+** for the game engine and models
- **JavaFX** (with FXML + CSS) for the desktop UI in V2/V3
- **Eclipse** project format (`.project`/`.classpath`) for V1–V3; **Maven** (`pom.xml`) for the V4 rewrite
- Bundled image assets for cards, marbles, and player icons, plus `.mp3` sound effects for game events (card play, marble movement, win/lose, alerts)

## Getting Started

The most feature-complete, playable build is **`JackarooProject/Milestone03/JackarooV3`**.

### Run with Eclipse (recommended, V3)

1. Install the [e(fx)clipse](https://www.eclipse.org/efxclipse/) plugin for JavaFX support.
2. In Eclipse, `File > Import > Existing Projects into Workspace` and select `JackarooProject/Milestone03/JackarooV3`.
3. Run `src/application/Main.java` as a Java Application.

### Run with Maven (V4 scaffold)

```bash
cd JackarooProject/JackarooV4
mvn javafx:run
```

> Note: V4 is an early rewrite scaffold and does not yet include the full game engine found in V1–V3.

## Assets

Card, marble, and player-icon artwork, along with the board layout and sound effects, live under `JackarooProject/jackaroo.cards/`, `jackaroo.marbles/`, `jackaroo.player.icons/`, and `jackaroo.sound.effects/`, and are shared across all versions of the game.
