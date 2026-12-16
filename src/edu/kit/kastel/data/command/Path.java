package edu.kit.kastel.data.command;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.data.MoveDirection;
import edu.kit.kastel.data.graph.Node;
import edu.kit.kastel.data.graph.SolutionTree;
import edu.kit.kastel.exceptions.CommandErrorException;
import edu.kit.kastel.exceptions.PathFailException;

import java.util.Collections;
import java.util.List;

/**
 * The Path command calculates and displays the optimal path for the rover to reach the target. This command uses
 * the SolutionTree to find the path and outputs each step required to move from the rover's current position to
 * the target.
 * <p>
 * The directions for movement are printed as strings: "right", "left", "up", and "down", based on the calculated path.
 * <p>
 * If no path is found, a PathFailException is thrown.
 *
 * @author ucygn
 * @version 0.4.1
 */
public class Path implements Command {

    private static final String PATH_COMMEND_COUNT_INDICATOR = "PATH ";
    private static final String EMPTY_STRING = "";
    private final DataAuthority dataAuthority;

    /**
     * Constructs a Path command with the specified DataAuthority.
     * <p>
     * This constructor initializes the Path command with the provided DataAuthority, which holds the terrain
     * and rover data. The command will calculate the optimal path for the rover.
     *
     * @param dataAuthority the shared data authority containing terrain and rover information
     */
    public Path(DataAuthority dataAuthority) {
        this.dataAuthority = dataAuthority;
    }

    /**
     * Executes the Path command by calculating the optimal path for the rover from its current position to the
     * target position using the SolutionTree. The path directions are printed step by step in the console.
     * <p>
     * If no path is found, a PathFailException is thrown.
     */
    @Override
    public void execute() throws PathFailException, CommandErrorException {
        SolutionTree solutionTree = new SolutionTree(this.dataAuthority);
        List<Node> path = solutionTree.findPath();

        if (path == null || path.isEmpty()) {
            throw new PathFailException();
        }
        // Reverse path to get directions from start to target
        Collections.reverse(path);

        // Print the number of steps in the path
        System.out.println(PATH_COMMEND_COUNT_INDICATOR + (path.size() - 1));

        // Iterate over the path and print directions for each step
        for (int i = 0; i < path.size() - 1; i++) {
            Node currentNode = path.get(i);
            Node nextNode = path.get(i + 1);
            String direction = calculateDirection(currentNode, nextNode);
            System.out.println(direction);
        }
    }

    /**
     * Calculates the direction between two nodes based on their coordinates. This method is used to determine
     * the movement direction for each step of the path.
     * @param from the starting node
     * @param to the destination node
     * @return the direction as a string: "right", "left", "up", or "down"
     */
    private String calculateDirection(Node from, Node to) {
        int directionX = to.coordinates[0] - from.coordinates[0];
        int directionY = to.coordinates[1] - from.coordinates[1];

        if (directionX == 1 && directionY == 0) {
            return MoveDirection.RIGHT.toString().toLowerCase();
        } else if (directionX == -1 && directionY == 0) {
            return MoveDirection.LEFT.toString().toLowerCase();
        } else if (directionX == 0 && directionY == 1) {
            return MoveDirection.DOWN.toString().toLowerCase();
        } else if (directionX == 0 && directionY == -1) {
            return MoveDirection.UP.toString().toLowerCase();
        }
        return EMPTY_STRING;
    }
}