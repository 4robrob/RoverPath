package edu.kit.kastel.exceptions;

/**
 * Thrown to indicate that no valid path could be found from the rover's current position to the target on the terrain.
 * <p>
 * This exception is used in scenarios where pathfinding algorithms fail to determine a navigable route, such as
 * when obstacles completely block the target or the terrain configuration is invalid.
 *
 * @author ucygn
 * @version 0.3.1
 */
public class PathFailException extends Exception {
    /**
     * Constructs a new PathFailException with no detail message.
     * <p>
     * The exception is initialized with an empty string as its detail message.
     */
    public PathFailException() {
        super("");
    }
}