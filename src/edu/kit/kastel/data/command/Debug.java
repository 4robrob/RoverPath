package edu.kit.kastel.data.command;

import edu.kit.kastel.data.DataAuthority;

/**
 * The Debug command prints the current state of the terrain.
 * This class is part of the Command design pattern and is used to
 * display the terrain stored in the DataAuthority.
 * <p>
 * The terrain is printed row by row, with each row ending with a newline character. This command is
 * primarily intended for debugging purposes allowing developers to inspect the terrain layout in its current state.
 *
 * @author ucygn
 * @version 0.2.1
 */
public class Debug implements Command {

    private static final String EMPTY_STRING = "";
    private final DataAuthority dataAuthority;

    /**
     * Constructs a Debug command with the specified DataAuthority.
     * <p>
     * This constructor initializes the command with the shared DataAuthority that contains the terrain to be printed.
     *
     * @param dataAuthority the shared data authority containing the terrain
     */
    public Debug(DataAuthority dataAuthority) {
        this.dataAuthority = dataAuthority;
    }


    /**
     * Executes the debug command by printing the current terrain to the console.
     * <p>
     * Each row of the terrain is printed on a new line. This method is mainly used for debugging purposes,
     * allowing developers to visually inspect the terrain in its current state during the program's execution.
     */
    @Override
    public void execute() {
        for (int y = 0; y < this.dataAuthority.terrain[0].length; y++) {
            for (int x = 0; x < this.dataAuthority.terrain.length; x++) {
                System.out.print(this.dataAuthority.terrain[x][y]);
            }
            System.out.println(EMPTY_STRING);
        }
    }
}