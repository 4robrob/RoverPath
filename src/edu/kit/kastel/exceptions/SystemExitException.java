package edu.kit.kastel.exceptions;

/**
 * Thrown to indicate that the system should terminate its execution.
 * <p>
 * This exception can be used in scenarios where an intentional and clean termination of the system is required,
 * such as handling an explicit "exit" command in a user interface or shutting down the application
 * due to critical conditions.
 *
 * @author ucygn
 * @version 0.2.1
 */
public class SystemExitException extends Exception {
    /**
     * Constructs a new SystemExitException with no detail message.
     * <p>
     * The exception is initialized with an empty string as its detail message.
     * This constructor is typically used when the primary goal is to signal a system termination event.
     */
    public SystemExitException() {
        super("");
    }
}