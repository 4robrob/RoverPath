package edu.kit.kastel.data.graph;

import edu.kit.kastel.TestHelper;
import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.exceptions.CommandErrorException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.fail;

class SolutionTreeTest {

    @Test
    void straightPath() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R   x");
        List<Node> path = new SolutionTree(dataAuthority).findPath();
        // 4 steps, so 5 nodes including the start
        assertEquals(5, path.size());
    }

    @Test
    void shortestPathLeadsAroundTheWall() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R |x", "  | ", "    ");
        List<Node> path = new SolutionTree(dataAuthority).findPath();
        assertEquals(8, path.size());
    }

    @Test
    void roverOnTheTargetNeedsNoStep() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("X  ");
        List<Node> path = new SolutionTree(dataAuthority).findPath();
        assertEquals(1, path.size());
    }

    @Test
    void noPathIfTheTargetIsBlocked() throws CommandErrorException {
        DataAuthority dataAuthority = TestHelper.createDataAuthority("R|x");
        assertNull(new SolutionTree(dataAuthority).findPath());
    }

    @Test
    void noRoverGivesAnErrorInsteadOfACrash() {
        DataAuthority dataAuthority = new DataAuthority();
        dataAuthority.terrain = TestHelper.toTerrain("  x");
        try {
            new SolutionTree(dataAuthority);
            fail("without a rover there is no start for the search");
        } catch (CommandErrorException e) {
            // expected
        }
    }
}
