package edu.kit.kastel.io;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.exceptions.CommandErrorException;
import edu.kit.kastel.exceptions.SystemExitException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.fail;

class InputHandlerTest {

    private final InputStream originalInput = System.in;

    @AfterEach
    void resetInput() {
        System.setIn(this.originalInput);
    }

    @Test
    void wrongCommandsGiveAnError() throws SystemExitException {
        // all of these used to crash the program or were accepted as another command
        String[] inputs = {"new", "new 3", "new a b", "new 3 3 3", "quitfoo"};
        for (String input : inputs) {
            System.setIn(new ByteArrayInputStream((input + "\n").getBytes()));
            InputHandler inputHandler = new InputHandler(new DataAuthority());
            try {
                inputHandler.parse();
                fail("there should be an error for: " + input);
            } catch (CommandErrorException e) {
                // expected
            }
        }
    }

    @Test
    void hugeTerrainGivesAnErrorInsteadOfOutOfMemory() throws SystemExitException {
        System.setIn(new ByteArrayInputStream("new 2147483647 2147483647\n".getBytes()));
        InputHandler inputHandler = new InputHandler(new DataAuthority());
        try {
            inputHandler.parse();
            fail("such a big terrain is not possible");
        } catch (CommandErrorException e) {
            // expected
        }
    }

    @Test
    void endOfInputEndsTheProgram() throws CommandErrorException {
        System.setIn(new ByteArrayInputStream("".getBytes()));
        InputHandler inputHandler = new InputHandler(new DataAuthority());
        try {
            inputHandler.parse();
            fail("without input the program has to end");
        } catch (SystemExitException e) {
            // expected
        }
    }
}
