package edu.kit.kastel.data;

/**
 * The enum MoveDirection represents the possible directions in which an entity (such as the rover) can move
 * within the terrain.
 * <p>
 * This enum contains four possible movement directions: RIGHT, LEFT, UP, and DOWN.
 * These directions are used to control the movement of the rover on the terrain grid.
 *
 * @author ucygn
 * @version 0.3.1
 */
public enum MoveDirection {
    /**
     * Represents a movement to the right. This direction moves the entity horizontally along the positive x-axis.
     */
    RIGHT,
    /**
     * Represents a movement to the left. This direction moves the entity horizontally along the negative x-axis.
     */
    LEFT,
    /**
     * Represents a movement upward. This direction moves the entity vertically along the negative y-axis.
     */
    UP,
    /**
     * Represents a movement downward. This direction moves the entity vertically along the positive y-axis.
     */
    DOWN;
}