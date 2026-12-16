package edu.kit.kastel;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.data.command.New;
import edu.kit.kastel.exceptions.CommandErrorException;

/**
 * Small helper methods for the tests.
 */
public final class TestHelper {

    private TestHelper() {
    }

    /**
     * Converts text rows to the terrain array of the program. The first index is x, the second index is y.
     *
     * @param rows the rows of the terrain, all rows have the same length
     * @return the terrain array
     */
    public static char[][] toTerrain(String... rows) {
        char[][] terrain = new char[rows[0].length()][rows.length];
        for (int y = 0; y < rows.length; y++) {
            for (int x = 0; x < rows[0].length(); x++) {
                terrain[x][y] = rows[y].charAt(x);
            }
        }
        return terrain;
    }

    /**
     * Creates a DataAuthority with the given terrain by using the New command.
     *
     * @param rows the rows of the terrain
     * @return the DataAuthority with the terrain
     * @throws CommandErrorException if the New command does not accept the terrain
     */
    public static DataAuthority createDataAuthority(String... rows) throws CommandErrorException {
        DataAuthority dataAuthority = new DataAuthority();
        New newCommand = new New(rows[0].length(), rows.length, toTerrain(rows), dataAuthority);
        newCommand.execute();
        return dataAuthority;
    }
}
