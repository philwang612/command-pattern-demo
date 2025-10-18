package fi.sade25.daotask;

import fi.sade25.daotask.concrete.LightOffCommand;
import fi.sade25.daotask.concrete.LightOnCommand;
import fi.sade25.daotask.invoker.RemoteButton;
import fi.sade25.daotask.receiver.Light;

public class Main {
    public static void main(String[] args) {
        // Client wires everything together
        Light livingRoomLight = new Light("Living Room");
        RemoteButton remote = new RemoteButton();

        // Turn the light ON
        remote.setCommand(new LightOnCommand(livingRoomLight));
        remote.press(); // prints: "Living Room light is ON"

        // Turn the light OFF
        remote.setCommand(new LightOffCommand(livingRoomLight));
        remote.press(); // prints: "Living Room light is OFF"

        // Undo last operation -> turn it back ON
        remote.undo();  // prints: "Living Room light is ON"
    }
}
