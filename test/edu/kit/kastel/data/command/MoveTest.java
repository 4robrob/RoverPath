package edu.kit.kastel.data.command;

import edu.kit.kastel.TestHelper;
import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.data.MoveDirection;
import edu.kit.kastel.exceptions.CommandErrorException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class MoveTest {

    @Test
    void roverMovesTheGivenSteps() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R   x");
        new Move(MoveDirection.RIGHT, 2, dataAuthority).execute();
        assertArrayEquals(TestHelper.toTerrain("  R x"), dataAuthority.terrain);
    }

    @Test
    void roverStopsInFrontOfAWall() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R |x");
        new Move(MoveDirection.RIGHT, 5, dataAuthority).execute();
        assertArrayEquals(TestHelper.toTerrain(" R|x"), dataAuthority.terrain);
    }

    @Test
    void roverStopsAtTheBoundary() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R  x");
        new Move(MoveDirection.LEFT, 3, dataAuthority).execute();
        assertArrayEquals(TestHelper.toTerrain("R  x"), dataAuthority.terrain);
    }

    @Test
    void roverOnTheTargetIsShownAsBigX() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R x");
        new Move(MoveDirection.RIGHT, 2, dataAuthority).execute();
        assertArrayEquals(TestHelper.toTerrain("  X"), dataAuthority.terrain);
    }
}
