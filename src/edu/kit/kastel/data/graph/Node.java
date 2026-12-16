package edu.kit.kastel.data.graph;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.data.TerrainType;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import static edu.kit.kastel.data.DataAuthority.PASSABLE_FIELD_SYMBOL;
import static edu.kit.kastel.data.DataAuthority.TARGET_SYMBOL;
import static edu.kit.kastel.data.DataAuthority.TARGET_AND_ROVER_SYMBOL;
import static edu.kit.kastel.data.DataAuthority.ROVER_SYMBOL;

/**
 * The Node class represents a node in a graph used for pathfinding. Each node holds coordinates on the terrain
 * and references to neighboring nodes. It also stores information about the terrain type at that specific coordinate.
 * <p>
 * This class is used in the graph traversal algorithms, such as BFS, to find a path through a terrain
 * by considering the passable and impassable terrain types.
 *
 * @author ucygn
 * @version 0.3.1
 */
public class Node {
    private static final String COORDINATES_SEPARATOR = ",";

    /**
     * The Coordinates of the node, represented as an array [x, y].
     */
    public final int[] coordinates;
    private final DataAuthority dataAuthority;
    private final Node parent;


    /**
     * Constructs a new Node with the specified coordinates, parent node, and data authority.
     *
     * @param coordinates   the coordinates of the node
     * @param parent        the parent node from which this node is derived
     * @param dataAuthority the shared data authority containing the terrain information
     */
    public Node(int[] coordinates, Node parent, DataAuthority dataAuthority) {
        this.coordinates = coordinates;
        this.parent = parent;
        this.dataAuthority = dataAuthority;
    }

    private void addNeighbour(Node neighbour, List<Node> neighbours) {
        // Checks if the neighbor is within bounds and if it is passable
        if (!dataAuthority.isOnMap(neighbour.coordinates[0], neighbour.coordinates[1])) {
            return;
        }

        // Prevents revisiting the parent node
        if (this.parent != null && Arrays.equals(this.parent.coordinates, neighbour.coordinates)) {
            return;
        } else if (neighbour.getTerrainType() == TerrainType.UN_PASSABLE) {
            return;
        }
        neighbours.add(neighbour);
    }

    /**
     * Finds and returns the neighboring nodes of the current node. This method considers only the nodes
     * with passable terrain.
     *
     * @return a list of neighboring nodes with passable terrain
     */
    protected List<Node> findNeighbours() {
        List<Node> neighbours = new LinkedList<>();
        int[] neighbourCoordinates = new int[] {this.coordinates[0] + 1, this.coordinates[1]};
        this.addNeighbour(new Node(neighbourCoordinates, this, this.dataAuthority), neighbours);

        neighbourCoordinates = new int[] {this.coordinates[0] - 1, this.coordinates[1]};
        this.addNeighbour(new Node(neighbourCoordinates, this, this.dataAuthority), neighbours);

        neighbourCoordinates = new int[] {this.coordinates[0], this.coordinates[1] + 1};
        this.addNeighbour(new Node(neighbourCoordinates, this, this.dataAuthority), neighbours);

        neighbourCoordinates = new int[] {this.coordinates[0], this.coordinates[1] - 1};
        this.addNeighbour(new Node(neighbourCoordinates, this, this.dataAuthority), neighbours);
        return neighbours;
    }

    /**
     * Gets the type of terrain at the coordinates of this node. The terrain types are determined by the character
     * at the corresponding coordinates in the terrain map.
     *
     * @return the terrain type at this node's location
     */
    protected TerrainType getTerrainType() {
        char currentNodesTerrain = this.dataAuthority.terrain[this.coordinates[0]][this.coordinates[1]];
        if (currentNodesTerrain == PASSABLE_FIELD_SYMBOL) {
            return TerrainType.PASSABLE;
        } else if (currentNodesTerrain == TARGET_SYMBOL) {
            return TerrainType.TARGET;
        } else if (currentNodesTerrain == ROVER_SYMBOL) {
            return TerrainType.ROVER;
        } else if (currentNodesTerrain == TARGET_AND_ROVER_SYMBOL) {
            return TerrainType.TARGET_AND_ROVER;
        } else {
            return TerrainType.UN_PASSABLE;
        }
    }

    /**
     * Gets a unique identifier for this node based on its coordinates.
     *
     * @return a string representing the node's unique identifier
     */
    public String getIdentifier() {
        return coordinates[0] + COORDINATES_SEPARATOR + coordinates[1];
    }

    /**
     * Gets the list of all parent nodes in the path from the current node to the root node.
     *
     * @return a list of parent nodes starting from the current node
     */
    protected List<Node> getParents() {
        List<Node> myParents = new LinkedList<>();
        myParents.add(this);
        if (this.parent == null) {
            return myParents;
        }
        myParents.addAll(this.parent.getParents());
        return myParents;
    }
}