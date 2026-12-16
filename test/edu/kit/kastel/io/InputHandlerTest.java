package edu.kit.kastel.io;

import edu.kit.kastel.data.DataAuthority;
import edu.kit.kastel.exceptions.CommandErrorException;
import edu.kit.kastel.exceptions.SystemExitException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertThrows;

class InputHandlerTest {

    private final InputStream originalInput = System.in;

    @AfterEach
    void resetInput() {
        System.setIn(this.originalInput);
    }

    @Test
    void wrongCommandsGiveAnError() {
        // all of these used to crash the program or were accepted as another command
        String[] inputs = {"new", "new 3", "new a b", "new 3 3 3", "quitfoo"};
        for (String input : inputs) {
            System.setIn(new ByteArrayInputStream((input + "\n").getBytes()));
            InputHandler inputHandler = new InputHandler(new DataAuthority());
            assertThrows(CommandErrorException.class, () -> {
                inputHandler.parse();
            }, "there should be an error for: " + input);
        }
    }

    @Test
    void hugeTerrainGivesAnErrorInsteadOfOutOfMemory() {
        System.setIn(new ByteArrayInputStream("new 2147483647 2147483647\n".getBytes()));
        InputHandler inputHandler = new InputHandler(new DataAuthority());
        assertThrows(CommandErrorException.class, () -> {
            inputHandler.parse();
        }, "such a big terrain is not possible");
    }

    @Test
    void endOfInputEndsTheProgram() {
        System.setIn(new ByteArrayInputStream("".getBytes()));
        InputHandler inputHandler = new InputHandler(new DataAuthority());
        assertThrows(SystemExitException.class, () -> {
            inputHandler.parse();
        }, "without input the program has to end");
    }
}