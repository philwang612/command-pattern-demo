package fi.sade25.daotask;

import fi.sade25.daotask.concrete.LightOffCommand;
import fi.sade25.daotask.concrete.LightOnCommand;
import fi.sade25.daotask.invoker.RemoteButton;
import fi.sade25.daotask.receiver.Light;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExampleTest {

    @Test
    void lightShouldReactToCommandsAndUndo() {
        Light light = new Light("Test");
        RemoteButton remote = new RemoteButton();

        remote.setCommand(new LightOnCommand(light));
        remote.press();
        assertTrue(light.isOn(), "Light should be ON after ON command");

        remote.setCommand(new LightOffCommand(light));
        remote.press();
        assertFalse(light.isOn(), "Light should be OFF after OFF command");

        remote.undo(); // undo OFF -> ON
        assertTrue(light.isOn(), "Light should be ON after undo");
    }
}