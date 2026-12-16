package edu.kit.kastel.exceptions;

/**
 * Thrown to indicate that an error occurred while processing a command.
 * <p>
 * This exception is typically used to signal invalid commands, invalid arguments, or other issues that
 * prevent a command from being executed correctly.
 * <p>
 * It extends Exception and provides a default constructor for creating an instance of the exception
 * with no detailed message.
 *
 * @author ucygn
 * @version 0.3.1
 */
public class CommandErrorException extends Exception {
    /**
     * Constructs a new CommandErrorException with no detail message.
     * <p>
     * The exception is initialized with an empty string as its detail message.
     */
    public CommandErrorException() {
        super("");
    }
}