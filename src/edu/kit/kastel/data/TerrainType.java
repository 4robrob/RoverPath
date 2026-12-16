package edu.kit.kastel.data;

/**
 * Represents the different types of terrain that can exist on the map. Each terrain type defines the
 * characteristics and restrictions of a specific field.
 * <p>
 * This enumeration is used to classify the terrain into categories such as passable, impassable, or
 * special states like containing the rover or the target.
 *
 * @author ucygn
 * @version 0.3.1
 */
public enum TerrainType {
    /**
     * A field that the rover can traverse. This type represents a terrain cell that is open and
     * does not contain obstacles.
     */
    PASSABLE,
    /**
     * A field that the rover cannot traverse, such as obstacles. This type represents terrain that
     * blocks movement and cannot be crossed.
     */
    UN_PASSABLE,
    /**
     * A field representing the target location. This type represents a terrain cell where the target is located.
     */
    TARGET,
    /**
     * A field currently occupied by the rover. This type represents the terrain cell where the
     * rover is currently located.
     */
    ROVER,
    /**
     * A field containing both the rover and the target. This type represents a terrain cell where
     * both the rover and the target are present simultaneously.
     */
    TARGET_AND_ROVER;
}