package edu.kit.kastel.data.command;

import edu.kit.kastel.exceptions.CommandErrorException;
import edu.kit.kastel.exceptions.PathFailException;
import edu.kit.kastel.exceptions.SystemExitException;

/**
 * Represents a generic command that can be executed within the application. This interface is part of the
 * Command design pattern and serves as the base for all specific commands that encapsulate distinct operations.
 * <p>
 *     Implementing classes should provide specific logic in the execute method to carry out the intended operation.
 * </p>
 * <p>
 *     The command's execution may throw various exceptions, including CommandErrorException, PathFailException and
 *     SystemExitException.
 * </p>
 *
 * @author ucygn
 * @version 0.3.1
 */
public interface Command {
    /**
     * Executes the command's operation. This method should be implemented by concrete command classes to
     * define the specific behavior of the command
     *
     * @throws CommandErrorException when a general error occurs during command execution.
     * @throws PathFailException     when the command fails to find a valid path.
     * @throws SystemExitException   when the quit command triggers an exit of the system.
     */
    void execute() throws CommandErrorException, PathFailException, SystemExitException;
}
