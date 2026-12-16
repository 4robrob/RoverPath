package edu.kit.kastel.data.command;

import edu.kit.kastel.exceptions.SystemExitException;

/**
 * The Quit command terminates the application by throwing a SystemExitException. This command is used to
 * signal the system to exit the main command loop.
 * <p>
 * The SystemExitException is caught in the main loop to perform any necessary cleanup before shutting down
 * the application.
 *
 *  @author ucygn
 *  @version 0.3.1
 */
public class Quit implements Command {

    /**
     * Executes the quit command by throwing a SystemExitException.
     * <p>
     * This exception is intended to terminate the application and should be handled
     * by the main command loop.
     *
     * @throws SystemExitException always thrown to indicate system exit
     */
    @Override
    public void execute() throws SystemExitException {
        throw new SystemExitException();
    }
}
