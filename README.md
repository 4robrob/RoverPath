# 🚙 RoverPath

![Java](https://img.shields.io/badge/Java-17-orange)
![Build](https://img.shields.io/badge/build-Maven-blue)
![Tests](https://img.shields.io/badge/tests-JUnit%205-green)

A small command line program that takes over the navigation of a Mars rover.
You describe a 2D map, drive the rover around by hand, or let the program find the
**shortest path** to the target.

Originally a university assignment. I added tests, fixed a few bugs I found with them
and set the project up with Maven.

## ✨ Features

- Create a map of any size from text input
- Move the rover step by step (it stops in front of walls and at the map border)
- Find the shortest path to the target with breadth-first search (BFS)
- Show the path directly in the map (`debug-path`)
- Errors never crash the program, they just print `ERROR` or `FAIL`

## 🗺️ The map

The map is entered row by row. One character is one field.

| Symbol | Meaning |
|:------:|---------|
| `R` | the rover |
| `x` | the target |
| `X` | rover and target on the same field |
| ` ` (space) | free field |
| `\|` `_` `/` `\` `*` | walls, the rover cannot pass |

A valid map has exactly **one** rover and **one** target.
`x` is the column (to the right), `y` is the row (downwards), the top left field is `(0, 0)`.

## ⌨️ Commands

| Command | What it does |
|---------|--------------|
| `new <width> <height>` | Creates a new map. The next `<height>` lines are the rows, each exactly `<width>` characters long |
| `up` `down` `left` `right` `[steps]` | Moves the rover. Without a number it moves one step. It stops at a wall or at the border |
| `debug` | Prints the current map |
| `path` | Prints the number of steps to the target and then one direction per line |
| `debug-path` | Prints the map with the shortest path marked as dots (`.`) |
| `quit` | Ends the program |

Output of the program:

- `PATH <n>` followed by the directions, if a path exists
- `FAIL` if the target cannot be reached
- `ERROR` for an invalid command or a command that cannot be executed (for example a command before the first `new`)

## 📟 Example

Input:

```
new 5 3
R | x
  | *
    *
debug
path
debug-path
down 2
right 3
debug
foo
quit
```

Output:

```
R | x
  | *
    *
PATH 8
right
down
down
right
right
up
up
right
R.|.x
 .|.*
 ...*
  | x
  | *
   R*
ERROR
```

The wall in the middle forces a detour, so the rover needs 8 steps instead of 4.

## 🧠 How it works

```mermaid
flowchart LR
    Main -->|parse| InputHandler
    InputHandler -->|creates| Command
    Main -->|execute| Command
    Command -->|reads and changes| DataAuthority
```

- **Command pattern:** every command is its own class with an `execute()` method
  (`New`, `Move`, `Path`, `DebugPath`, `Debug`, `Quit`). `InputHandler` turns a line of text into a command
  object and `Main` runs it.
- **Errors:** custom exceptions (`CommandErrorException`, `PathFailException`, `SystemExitException`)
  are caught in `Main`, which prints `ERROR` or `FAIL` or ends the program.
- **`DataAuthority`:** holds the map and small helper methods like `canMoveTo`.
- **Path finding:** `SolutionTree` does a BFS with a queue and a set of visited fields.
  Every `Node` knows its parent, so the path can be read backwards from the target.
  All steps cost the same, so BFS always finds a shortest path.
  The running time is O(width × height), because every field is visited at most once.

## 📁 Project structure

```
.
├── pom.xml
├── src/edu/kit/kastel
│   ├── Main.java
│   ├── io/                InputHandler
│   ├── data/              DataAuthority, MoveDirection, TerrainType, TerrainSymbols
│   │   ├── command/       Command, New, Move, Path, DebugPath, Debug, Quit
│   │   └── graph/         Node, SolutionTree
│   └── exceptions/        CommandErrorException, PathFailException, SystemExitException
└── test/edu/kit/kastel    JUnit tests
```

## 🔧 Build and run

You need a JDK (17 or newer) and [Maven](https://maven.apache.org/).

```bash
mvn test        # compile and run the tests
mvn package     # build the JAR in target/
java -jar target/rover-1.0.jar
```

Then type the commands from above. Input can also be piped in:

```bash
java -jar target/rover-1.0.jar < commands.txt
```

## ✅ Tests

The tests use JUnit 5 and run with `mvn test`. They check for example:

- a valid map is stored, maps without rover or with two targets are rejected
- the rover stops in front of walls and at the border
- the shortest path length with and without a wall in the way
- no path if the target is enclosed
- invalid commands like `new` without numbers give `ERROR` instead of a crash

Some of these tests show bugs that were in the first version, for example a failed `new` overwrote the old map,
and a map without a rover caused a `NullPointerException`.

## 🔍 What I would improve

- `DataAuthority.terrain` is a public field. It should be private with getter methods.
- `Move` and `getTerrainType` contain duplicated code.
- `Node.getParents()` is recursive, so a very long path could cause a `StackOverflowError`. A loop would be safer.
- There are no tests for the printed output of `path` and `debug-path` yet.
- A Dockerfile and a GitHub Actions workflow that runs `mvn test` on every push.

## 👤 Author

Robin ([@4robrob](https://github.com/4robrob))

## 📄 License

See [LICENSE](LICENSE).
