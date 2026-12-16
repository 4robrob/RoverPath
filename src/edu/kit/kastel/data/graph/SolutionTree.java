package edu.kit.kastel.data.graph;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.data.TerrainType;
import edu.kit.kastel.exceptions.CommandErrorException;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/**
 * The SolutionTree class represents a tree structure used to find a path through the terrain from the
 * rover's current position to the target.
 * <p>
 * The SolutionTree uses a breadth-first search (BFS) approach to explore neighboring nodes.
 * The search continues until a target node is found or the search space is exhausted.
 *
 * @author ucygn
 * @version 0.3.1
 */
public class SolutionTree {
    private final Queue<Node> nodeQueue;
    private final Set<String> visitedNodes;
    private final DataAuthority dataAuthority;

    /**
     * Instantiates a new SolutionTree with a reference to the data authority, which contains the terrain information.
     * It initializes the search by adding the rover's current position as the root node of the tree.
     *
     * @param dataAuthority the data authority containing the terrain and rover's position
     * @throws CommandErrorException if no terrain doesn't contain something at all or if no rover was found
     */
    public SolutionTree(DataAuthority dataAuthority) throws CommandErrorException {
        this.dataAuthority = dataAuthority;
        this.nodeQueue = new LinkedList<>();
        this.visitedNodes = new HashSet<>();

        int[] roverCoordinates = dataAuthority.getRoverCoordinates();
        if (roverCoordinates == null) {
            throw new CommandErrorException();
        }

        Node rootNode = new Node(roverCoordinates, null, dataAuthority);
        this.nodeQueue.add(rootNode);
        this.visitedNodes.add(rootNode.getIdentifier());
    }

    /**
     * Performs a breadth-first search (BFS) to find a path from the rover's current position to the target.
     * The method iterates through all neighboring nodes and explores them until the target is found.
     * If the target is reached, it returns the list of nodes that represent the path from the rover to the target.
     * If the target is not found, it returns null.
     * <p>
     * If the number of iterations exceeds the size of the terrain, the search will be aborted.
     *
     * @return a list of nodes representing the path from the rover to the target, or null if no path is found
     */
    public List<Node> findPath() {

        int maxIterations = dataAuthority.terrain.length * dataAuthority.terrain[0].length;
        while (!this.nodeQueue.isEmpty()) {
            if (maxIterations == 0) {
                return null;
            } else {
                maxIterations--;
            }
            Node node = this.nodeQueue.poll();
            // Check if the current node is the target or a combined target and rover
            if (node.getTerrainType() == TerrainType.TARGET || node.getTerrainType() == TerrainType.TARGET_AND_ROVER) {
                return node.getParents();
            }
            // Add all neighboring nodes to the queue for exploration
            List<Node> neighbours = node.findNeighbours();
            for (Node neighbour : neighbours) {
                String identifier = neighbour.getIdentifier();
                if (!visitedNodes.contains(identifier)) {
                    visitedNodes.add(identifier);
                    this.nodeQueue.add(neighbour);
                }
            }
        }
        return null;
    }
}