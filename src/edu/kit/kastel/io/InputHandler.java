package edu.kit.kastel.io;

import edu.kit.kastel.data.MoveDirection;
import edu.kit.kastel.data.command.Command;
import edu.kit.kastel.data.command.Debug;
import edu.kit.kastel.data.command.DebugPath;
import edu.kit.kastel.data.command.Move;
import edu.kit.kastel.data.command.New;
import edu.kit.kastel.data.command.Path;
import edu.kit.kastel.data.command.Quit;
import edu.kit.kastel.exceptions.CommandErrorException;
import edu.kit.kastel.exceptions.SystemExitException;
import edu.kit.kastel.data.DataAuthority;

import java.util.Scanner;

import static edu.kit.kastel.data.TerrainSymbols.VALID_TERRAIN_SYMBOLS;

/**
 * Handles user input and parses commands for execution.
 * <p>
 * This class reads input from the user, identifies the intended command, and creates the appropriate
 * Command objects for execution. It validates inputs and handles errors, throwing exceptions for
 * invalid commands or arguments.
 * <p>
 * Supported commands are:
 * <ul>
 *     <li>new [width] [height]: Initializes a new map with given input by the user.</li>
 *     <li>quit: Exits the program.</li>
 *     <li>debug: Outputs the current map with the updated rover position.</li>
 *     <li>up, down, left, right [steps]: Moves the rover in the specified direction, until the rover moved the
 *     number of steps, or it detects an obstacle on the field in front of him..</li>
 *     <li>path: Computes the path to the target, outputs the number of necessary move commands and the
 *     corresponding commands in the right order.</li>
 *     <li>debug-path: Outputs the current map with the updated rover position and shows a visualized path to the target,
 *     if possible.</li>
 * </ul>
 *
 * @author ucygn
 * @version 0.6.1
 */
public class InputHandler {

    private static final String COMMAND_NEW = "new";
    private static final String COMMAND_QUIT = "quit";
    private static final String COMMAND_DEBUG = "debug";
    private static final String COMMAND_PATH = "path";
    private static final String COMMAND_DEBUG_PATH = "debug-path";
    private static final String COMMAND_MOVE_REGEX = "^(up|down|left|right)(\\s+\\d+)?$";
    private static final String COMMAND_ARGUMENT_SEPARATOR = " ";
    private static final int NEW_COMMAND_PARTS = 3;
    private final Scanner userInputReader = new Scanner(System.in);
    private final DataAuthority dataAuthority;


    /**
     * Instantiates a new Input handler.
     *
     * @param dataAuthority the data authority managing terrain and rover information
     */
    public InputHandler(DataAuthority dataAuthority) {
        this.dataAuthority = dataAuthority;
    }

    /**
     * Parses the user's input and returns the corresponding Command.
     *
     * @return the parsed command
     * @throws SystemExitException if the quit command is issued
     * @throws CommandErrorException if the input is invalid or no terrain is present
     */
    public Command parse() throws SystemExitException, CommandErrorException {
        // if there is no more input, the program ends like with the quit command
        if (!this.userInputReader.hasNextLine()) {
            throw new SystemExitException();
        }
        String line = this.userInputReader.nextLine();
        if (line.equals(COMMAND_QUIT)) {
            return this.parseQuit();
        }

        if (line.equals(COMMAND_NEW) || line.startsWith(COMMAND_NEW + COMMAND_ARGUMENT_SEPARATOR)) {
            return this.parseNew(line);
        } else {
            if (dataAuthority.terrain == null) {
                throw new CommandErrorException();
            }
        }

        if (line.matches(COMMAND_DEBUG)) {
            return this.parseDebug();

        } else if (line.matches(COMMAND_MOVE_REGEX)) {
            return this.parseMove(line);

        } else if (line.matches(COMMAND_PATH)) {
            return this.parsePath();
        
        } else if (line.matches(COMMAND_DEBUG_PATH)) {
            return this.parseDebugPath();

        } else {
            throw new CommandErrorException();
        }
    }

    private Command parseDebugPath() {
        return new DebugPath(this.dataAuthority);
    }

    private Command parsePath() {
        return new Path(this.dataAuthority);
    }

    private Command parseMove(String line) throws CommandErrorException {
        String[] split = line.split(COMMAND_ARGUMENT_SEPARATOR);

        if (split.length > 2) {
            throw new CommandErrorException();
        }
        //no need to catch IllegalArgumentException due to regex
        MoveDirection direction = MoveDirection.valueOf(split[0].toUpperCase());
        int steps;

        try {
            steps = split.length > 1 ? Integer.parseInt(split[1]) : 1;
        } catch (NumberFormatException nfe) {
            throw new CommandErrorException();
        }
        return new Move(direction, steps, this.dataAuthority);
    }

    private Command parseDebug() {
        return new Debug(this.dataAuthority);
    }


    private Command parseNew(String inputLine) throws CommandErrorException {
        String[] split = inputLine.split(COMMAND_ARGUMENT_SEPARATOR);
        if (split.length != NEW_COMMAND_PARTS) {
            throw new CommandErrorException();
        }

        int width;
        int height;
        try {
            width = Integer.parseInt(split[1]);
            height = Integer.parseInt(split[2]);
        } catch (NumberFormatException nfe) {
            throw new CommandErrorException();
        }

        if (width <= 0 || height <= 0) {
            throw new CommandErrorException();
        }

        char [][] terrain;
        try {
            terrain = new char[width][height];
        } catch (OutOfMemoryError oome) {
            // the terrain is too big
            throw new CommandErrorException();
        }

        for (int y = 0; y < height; y++) {
            if (!userInputReader.hasNextLine()) {
                throw new CommandErrorException();
            }
            String line = userInputReader.nextLine();

            //check for more data than expected
            if (line.length() != width) {
                throw new CommandErrorException();
            }
            for (int x = 0; x < width; x++) {
                char currentCharacter = line.charAt(x);
                if (!VALID_TERRAIN_SYMBOLS.contains(String.valueOf(currentCharacter))) {
                    throw new CommandErrorException();
                }
                terrain[x][y] = currentCharacter;
            }
        }
        return new New(width, height, terrain, this.dataAuthority);
    }

    private Command parseQuit() {
        return new Quit();
    }
}