package edu.kit.kastel.data;

import edu.kit.kastel.exceptions.CommandErrorException;

/**
 * The DataAuthority class serves as a centralized data manager for the terrain and its associated graph
 * representation. It provides utility methods to access and modify terrain-related data, such as the
 * rover's position and terrain types.
 * <p>
 * This class encapsulates the state of the terrain and offers methods for:
 * <ul>
 *     <li>Locating the rover's current position</li>
 *     <li>Checking if a coordinate is within map boundaries</li>
 *     <li>Retrieving terrain type at a specific coordinate</li>
 *     <li>Updating the rover's position on the map</li>
 * </ul>
 *
 * @author ucygn
 * @version 0.3.1
 */
public class DataAuthority {

    /**
     * Symbol representing the rover's position on the terrain.
     */
    public static final char ROVER_SYMBOL = 'R';

    /**
     * Symbol representing the target location on the terrain.
     */
    public static final char TARGET_SYMBOL = 'x';

    /**
     * Symbol representing a field where both the rover and the target are located.
     */
    public static final char TARGET_AND_ROVER_SYMBOL = 'X';

    /**
     * Symbol representing a passable field on the terrain.
     */
    public static final char PASSABLE_FIELD_SYMBOL = ' ';

    /**
     * A 2D array representing the terrain map. Each character corresponds to a terrain type or object.
     */
    public char[][] terrain;

    /**
     * Finds the current coordinates of the rover on the terrain.
     * <p>
     * The method iterates through the terrain and returns the coordinates of the rover. If the rover is not found,
     * it returns null.
     *
     * @return an array with the rover's x and y coordinates, or null if the rover is not found
     * @throws CommandErrorException if the given terrain is empty
     */
    public int [] getRoverCoordinates() throws CommandErrorException {
        if (this.terrain == null) {
            throw new CommandErrorException();
        }
        for (int y = 0; y < this.terrain[0].length; y++) {
            for (int x = 0; x < this.terrain.length; x++) {
                if (this.terrain[x][y] == ROVER_SYMBOL || this.terrain[x][y] == TARGET_AND_ROVER_SYMBOL) {
                    return new int[]{x, y};
                }
            }
        }
        return null;
    }

    /**
     * Checks whether the given coordinates are within the boundaries of the terrain.
     * <p>
     * This method verifies whether the provided x and y coordinates are valid for the given terrain.
     *
     * @param width  the x-coordinate to check
     * @param height the y-coordinate to check
     * @return true if the coordinates are within the terrain boundaries, false otherwise
     */
    public boolean isOnMap(int width, int height) {
        return width >= 0 && width < terrain.length && height >= 0 && height < terrain[0].length;
    }

    /**
     * Checks if it is possible to move to a given position.
     * <p>
     * This method verifies if the target coordinates are within the map and if the terrain is passable.
     *
     * @param positionX the x-coordinate of the position
     * @param positionY the y-coordinate of the position
     * @return true if the coordinates are passable, false otherwise
     */
    public boolean canMoveTo(int positionX, int positionY) {
        if (!this.isOnMap(positionX, positionY)) {
            return false;
        }
        TerrainType terrainType = this.getTerrainType(positionX, positionY);
        return terrainType != TerrainType.UN_PASSABLE;
    }

    /**
     * Retrieves the terrain type at the specified coordinates.
     * <p>
     * This method returns the terrain type (e.g., passable, target, rover, or un-passable) at the
     * specified coordinates.
     *
     * @param width  the x-coordinate that should be checked
     * @param height the y-coordinate that should be checked
     * @return the TerrainType at the specified coordinates
     */
    private TerrainType getTerrainType(int width, int height) {
        char currentPosition = terrain [width] [height];
        return switch (currentPosition) {
            case PASSABLE_FIELD_SYMBOL -> TerrainType.PASSABLE;
            case TARGET_SYMBOL -> TerrainType.TARGET;
            case ROVER_SYMBOL -> TerrainType.ROVER;
            case TARGET_AND_ROVER_SYMBOL -> TerrainType.TARGET_AND_ROVER;
            default -> TerrainType.UN_PASSABLE;
        };
    }

    /**
     * Updates the rover's position on the terrain.
     * <p>
     * This method updates the rover's position by clearing its previous location and placing the rover at
     * its new position. If the rover moves onto a target, the target state is reflected.
     *
     * @param oldX the previous x-coordinate of the rover
     * @param oldY the previous y-coordinate of the rover
     * @param newX the new x-coordinate of the rover
     * @param newY the new y-coordinate of the rover
     */
    public void updateRoverPosition(int oldX, int oldY, int newX, int newY) {
        if (terrain[oldX][oldY] == ROVER_SYMBOL) {
            terrain[oldX][oldY] = PASSABLE_FIELD_SYMBOL;
        } else if (terrain[oldX][oldY] == TARGET_AND_ROVER_SYMBOL) {
            terrain[oldX][oldY] = TARGET_SYMBOL;
        }

        if (terrain[newX][newY] == TARGET_SYMBOL) {
            terrain[newX][newY] = TARGET_AND_ROVER_SYMBOL;
        } else {
            terrain[newX][newY] = ROVER_SYMBOL;
        }
    }
}
