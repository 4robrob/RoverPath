package edu.kit.kastel.data.command;

import edu.kit.kastel.TestHelper;
import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.exceptions.CommandErrorException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.fail;

class NewTest {

    @Test
    void validTerrainIsStored() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R |", "  x");
        assertArrayEquals(TestHelper.toTerrain("R |", "  x"), dataAuthority.terrain);
    }

    @Test
    void terrainWithoutRoverIsRejected() {
        try {
            TestHelper.createDataAuthority("  x");
            fail("a terrain without rover must not be accepted");
        } catch (CommandErrorException e) {
            // expected
        }
    }

    @Test
    void terrainWithTwoTargetsIsRejected() {
        try {
            TestHelper.createDataAuthority("Rxx");
            fail("a terrain with two targets must not be accepted");
        } catch (CommandErrorException e) {
            // expected
        }
    }

    @Test
    void wrongNewKeepsTheOldTerrain() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R x");
        New newCommand = new New(3, 1, TestHelper.toTerrain("  x"), dataAuthority);
        try {
            newCommand.execute();
            fail("a terrain without rover must not be accepted");
        } catch (CommandErrorException e) {
            // expected
        }
        // used to be overwritten by the wrong terrain
        assertArrayEquals(TestHelper.toTerrain("R x"), dataAuthority.terrain);
    }
}
