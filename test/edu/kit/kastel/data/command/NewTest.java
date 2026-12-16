package edu.kit.kastel.data.command;

import edu.kit.kastel.TestHelper;
import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.exceptions.CommandErrorException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NewTest {

    @Test
    void validTerrainIsStored() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R |", "  x");
        assertArrayEquals(TestHelper.toTerrain("R |", "  x"), dataAuthority.terrain);
    }

    @Test
    void terrainWithoutRoverIsRejected() {
        assertThrows(CommandErrorException.class, () -> {
            TestHelper.createDataAuthority("  x");
        }, "a terrain without rover must not be accepted");
    }

    @Test
    void terrainWithTwoTargetsIsRejected() {
        assertThrows(CommandErrorException.class, () -> {
            TestHelper.createDataAuthority("Rxx");
        }, "a terrain with two targets must not be accepted");
    }

    @Test
    void wrongNewKeepsTheOldTerrain() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R x");
        New newCommand = new New(3, 1, TestHelper.toTerrain("  x"), dataAuthority);
        assertThrows(CommandErrorException.class, () -> {
            newCommand.execute();
        }, "a terrain without rover must not be accepted");
        // used to be overwritten by the wrong terrain
        assertArrayEquals(TestHelper.toTerrain("R x"), dataAuthority.terrain);
    }
}
