package edu.kit.kastel.data.command;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.exceptions.CommandErrorException;

import static edu.kit.kastel.data.TerrainSymbols.VALID_TERRAIN_SYMBOLS;

/**
 * The New command initializes the terrain in the DataAuthority with a new configuration. It validates the input
 * terrain symbols and updates the shared terrain map in the DataAuthority.
 * <p>
 * Supported terrain symbols are: R, x, X, |, _, /, \\, space (' '), and *. Any invalid symbol in the provided
 * terrain will result in a CommandErrorException. Additionally, exactly one 'R' (rover) and one 'x' or 'X' (target)
 * must be present on the map.
 *
 *  @author ucygn
 *  @version 0.3.1
 */
public class New implements Command {

    private final char[][] terrain;
    private final int height;
    private final int width;
    private final DataAuthority dataAuthority;

    /**
     * Constructs a New command to initialize the terrain.
     * <p>
     * The constructor takes the terrain's width, height, and a 2D array representing the layout of the terrain.
     * It also receives a DataAuthority instance which will be updated with the new terrain configuration.
     *
     * @param width         the width of the terrain
     * @param height        the height of the terrain
     * @param terrain       a 2D array representing the terrain layout
     * @param dataAuthority the shared data authority to be updated with the new terrain
     */
    public New(int width, int height, char [][] terrain, DataAuthority dataAuthority) {
        this.width = width;
        this.height = height;
        this.terrain = terrain;
        this.dataAuthority = dataAuthority;
    }

    /**
     * Executes the New command by validating the provided terrain and updating the DataAuthority with the new
     * terrain configuration.
     * <p>
     * This method checks each symbol in the terrain array to ensure they are valid. If any invalid symbol is found,
     * a CommandErrorException is thrown. It also ensures that exactly one rover ('R' or 'X') and one target
     * ('x' or 'X') are present on the map. If any of these conditions are violated, a CommandErrorException is thrown.
     *
     * @throws CommandErrorException if any symbol in the terrain is invalid, or if there are no rover or target,
     *                               or if there are multiple rovers or targets.
     */

    @Override
    public void execute() throws CommandErrorException {
        // first check a local copy, so a wrong terrain does not replace the old one
        char[][] newTerrain = new char[this.width][this.height];
        boolean roverFound = false;
        boolean targetFound = false;

        // Iterate through each position in the terrain
        for (int x = 0; x < this.width; x++) {
            for (int y = 0; y < this.height; y++) {
                if (!VALID_TERRAIN_SYMBOLS.contains(String.valueOf(this.terrain[x][y]))) {
                    throw new CommandErrorException();
                }
                newTerrain[x][y] = this.terrain[x][y];

                // Check if the rover symbol is present
                if (newTerrain[x][y] == DataAuthority.ROVER_SYMBOL
                        || newTerrain[x][y] == DataAuthority.TARGET_AND_ROVER_SYMBOL) {
                    if (roverFound) {
                        throw new CommandErrorException();
                    }
                    roverFound = true;
                }

                // Check if the target symbol is present
                if (newTerrain[x][y] == DataAuthority.TARGET_SYMBOL
                        || newTerrain[x][y] == DataAuthority.TARGET_AND_ROVER_SYMBOL) {
                    if (targetFound) {
                        throw new CommandErrorException();
                    }
                    targetFound = true;
                }
            }
        }

        // Ensure exactly one rover and one target are present
        if (!roverFound || !targetFound) {
            throw new CommandErrorException();
        }

        this.dataAuthority.terrain = newTerrain;
    }
}