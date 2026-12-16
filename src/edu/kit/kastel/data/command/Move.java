package edu.kit.kastel.data.command;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.data.MoveDirection;
import edu.kit.kastel.exceptions.CommandErrorException;

/**
 * The Move command allows the rover to move in a specified direction for a specified number of steps.
 * The command ensures that the rover stops when encountering an obstacle or reaching the boundary of the map.
 * <p>
 * Supported directions are: right, left, up, down. The rover will attempt to move in the specified direction
 * step by step, and will stop moving if it encounters an obstacle or the map boundary.
 * <p>
 * If an invalid direction is provided or the rover's position cannot be determined, a CommandErrorException is thrown.
 *
 * @author ucygn
 * @version 0.3.1
 */
public class Move implements Command {
    private final DataAuthority dataAuthority;
    private final MoveDirection direction;
    private final int steps;

    /**
     * Constructs a Move command with the specified direction and steps.
     * <p>
     * The constructor initializes the move command with the given direction (right, left, up, down) and the number
     * of steps the rover should move in that direction. The command uses the specified DataAuthority to check for
     * obstacles and boundaries.
     *
     * @param direction     the direction to move (right, left, up, down)
     * @param steps         the number of steps to move in the specified directio
     * @param dataAuthority the shared data authority that holds terrain and rover information
     */
    public Move(MoveDirection direction, int steps, DataAuthority dataAuthority) {
        this.steps = steps;
        this.direction = direction;
        this.dataAuthority = dataAuthority;
    }

    /**
     * Executes the move command by moving the rover step by step in the specified direction.
     * <p>
     * The movement will continue in the specified direction until either the rover reaches the boundary of the map
     * or encounters an obstacle. If an invalid direction is provided or if the rover's position cannot be determined,
     * a CommandErrorException is thrown.
     * </p>
     *
     * @throws CommandErrorException if an invalid direction is provided or the rover's position cannot be determined
     */
    @Override
    public void execute() throws CommandErrorException {
        int[] roverPosition = dataAuthority.getRoverCoordinates();
        if (roverPosition == null) {
            throw new CommandErrorException();
        }

        // Move the rover in the specified direction
        switch (direction) {
            case RIGHT:
                moveRight(steps, roverPosition);
                break;
            case LEFT:
                moveLeft(steps, roverPosition);
                break;
            case UP:
                moveUp(steps, roverPosition);
                break;
            case DOWN:
                moveDown(steps, roverPosition);
                break;
            default:
                throw new CommandErrorException();
        }
    }

    private void moveDown(int steps, int[] roverPosition) {
        for (int i = 0; i < steps; i++) {
            int newX = roverPosition[0];
            int newY = roverPosition[1] + 1;

            if (!dataAuthority.canMoveTo(newX, newY)) {
                break;
            }

            updatePosition(roverPosition, newX, newY);
        }
    }

    private void moveUp(int steps, int[] roverPosition) {
        for (int i = 0; i < steps; i++) {
            int newX = roverPosition[0];
            int newY = roverPosition[1] - 1;

            if (!dataAuthority.canMoveTo(newX, newY)) {
                break;
            }
            updatePosition(roverPosition, newX, newY);
        }
    }

    private void moveLeft(int steps, int[] roverPosition) {
        for (int i = 0; i < steps; i++) {
            int newX = roverPosition[0] - 1;
            int newY = roverPosition[1];

            if (!dataAuthority.canMoveTo(newX, newY)) {
                break;
            }
            updatePosition(roverPosition, newX, newY);
        }
    }

    private void moveRight(int steps, int[] roverPosition) {
        for (int i = 0; i < steps; i++) {
            int newX = roverPosition[0] + 1;
            int newY = roverPosition[1];

            if (!dataAuthority.canMoveTo(newX, newY)) {
                break;
            }
            updatePosition(roverPosition, newX, newY);
        }
    }

    private void updatePosition(int[] roverPosition, int newX, int newY) {
        dataAuthority.updateRoverPosition(roverPosition[0], roverPosition[1], newX, newY);
        roverPosition[0] = newX;
        roverPosition[1] = newY;
    }
}