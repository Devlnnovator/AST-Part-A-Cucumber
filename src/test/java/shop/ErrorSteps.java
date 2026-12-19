package shop;

import io.cucumber.java.en.Then;
import static org.junit.jupiter.api.Assertions.*;

public class ErrorSteps {

    private final World world;

    public ErrorSteps(World world) {
        this.world = world;
    }

    @Then("the error message should be {string}")
    public void checkErrorMessage(String message) {
        assertNotNull(world.caughtException);
        assertEquals(message, world.caughtException.getMessage());
    }

    @Then("no error should occur")
    public void checkNoError() {
        assertNull(world.caughtException);
    }
}