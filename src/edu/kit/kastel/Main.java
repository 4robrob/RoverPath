package edu.kit.kastel;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.data.command.Command;
import edu.kit.kastel.exceptions.CommandErrorException;
import edu.kit.kastel.exceptions.PathFailException;
import edu.kit.kastel.exceptions.SystemExitException;
import edu.kit.kastel.io.InputHandler;

/**
 * The Main class handles the execution of the rover's navigation system and is the main entry point for the application.
 * <p>
 * This program takes over the task of the defective navigation system of the rover. The rover communicates with
 * the program via standard input and output. The program processes commands entered by the user to control the rover,
 * including moving, debugging, setting up the terrain, calculating paths to the target and handles
 * exceptions for termination or error reporting.
 * <p>
 * The program continuously reads user input, parses commands, and executes the corresponding actions.
 * If a command results in an error or invalid input, the program will print an error message and continue running.
 * The program stops when the "quit" command is received, which triggers a system termination.
 *
 * @author ucygn
 * @version 0.2.2
 */
public final class Main {
    private static final String COMMAND_ERROR_EXCEPTION_OUTPUT = "ERROR";
    private static final String PATH_FAIL_EXCEPTION_OUTPUT = "FAIL";
    private final DataAuthority dataAuthority = new DataAuthority();

    /**
     * Instantiates a new Main and continuously processes commands.
     * <p>
     * The main loop of the program reads commands from the user, parses them, and executes the corresponding
     * actions such as moving the rover or finding a path. If an error occurs during command processing, an error
     * message is displayed. The program continues to run until the "quit" command is entered, which
     * terminates the program.
     */
    private Main() {
        InputHandler inputHandler = new InputHandler(this.dataAuthority);
        while (true) {
            try {
                Command command = inputHandler.parse();
                command.execute();
            } catch (SystemExitException see) {
                break;
            } catch (CommandErrorException cee) {
                System.out.println(COMMAND_ERROR_EXCEPTION_OUTPUT);
            } catch (PathFailException pfe) {
                System.out.println(PATH_FAIL_EXCEPTION_OUTPUT);
            }
        }
    }

    /**
     * The entry point of the application.
     * <p>
     * This method creates a new instance of Main, which starts the application.
     *
     * @param args the input arguments, not used in this application
     */
    public static void main(String[] args) {
        new Main();
    }
}