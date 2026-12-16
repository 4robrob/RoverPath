package edu.kit.kastel.data.command;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.data.graph.Node;
import edu.kit.kastel.data.graph.SolutionTree;
import edu.kit.kastel.exceptions.CommandErrorException;
import edu.kit.kastel.exceptions.PathFailException;

import java.util.Collections;
import java.util.List;

/**
 * The DebugPath command is used to visualize the path found by the rover from its current position to the target.
 * This command prints the terrain with the path marked, allowing for debugging and visualization of the rover's
 * journey.
 * <p>
 * The path is calculated using the SolutionTree class and is marked on a copy of the terrain with a dot ('.') for
 * each step along the path, excluding the rover's position ('R') and the target ('x' or 'X'). The result is
 * printed row by row to the console.
 *
 * @author ucygn
 * @version 0.4.1
 */
public class DebugPath implements Command {

    private static final char PATH_SYMBOL = '.';
    private final DataAuthority dataAuthority;

    /**
     * Instantiates a new DebugPath command with the specified DataAuthority.
     * <p>
     * This constructor initializes the command with the shared DataAuthority that contains the terrain and allows
     * pathfinding operations.
     *
     * @param dataAuthority the shared data authority containing the terrain
     */
    public DebugPath(DataAuthority dataAuthority) {
        this.dataAuthority = dataAuthority;
    }

    /**
     * Executes the debug path command by calculating and printing the path from the rover's current position
     * to the target.
     * <p>
     * The method finds the path using the SolutionTree, reverses the path (as it is generated from target to rover),
     * and marks the path on a clone of the terrain. The updated terrain is printed to the console, where the path is
     * indicated with dots ('.'), and the rover and target positions are left unchanged.
     *
     * @throws PathFailException if no valid path can be found
     */

    @Override
    public void execute() throws PathFailException, CommandErrorException {

        SolutionTree solutionTree = new SolutionTree(this.dataAuthority);
        List<Node> path = solutionTree.findPath();

        if (path == null || path.isEmpty()) {
            throw new PathFailException();
        }
        // Reverse the path so that it can be displayed from the rover's position to the target
        Collections.reverse(path);

        // Create a deep copy of the terrain to avoid modifying the original
        char[][] terrainCopy = createDeepClone(this.dataAuthority.terrain);

        for (int i = 1; i < path.size(); i++) {
            Node node = path.get(i);
            int nodeX = node.coordinates[0];
            int nodeY = node.coordinates[1];

            if (terrainCopy[nodeX][nodeY] != DataAuthority.ROVER_SYMBOL
                    && terrainCopy[nodeX][nodeY] != DataAuthority.TARGET_SYMBOL
                    && terrainCopy[nodeX][nodeY] != DataAuthority.TARGET_AND_ROVER_SYMBOL) {
                terrainCopy[nodeX][nodeY] = PATH_SYMBOL;
            }
        }
        printTerrain(terrainCopy);
    }

    private void printTerrain(char[][] terrain) {
        for (int y = 0; y < terrain[0].length; y++) {
            for (char[] chars : terrain) {
                System.out.print(chars[y]);
            }
            System.out.println();
        }
    }

    private char[][] createDeepClone(char[][] terrain) {
        char[][] terrainClone = new char[terrain.length][terrain[0].length];
        for (int x = 0; x < terrain.length; x++) {
            System.arraycopy(terrain[x], 0, terrainClone[x], 0, terrain[0].length);
        }
        return terrainClone;
    }
}