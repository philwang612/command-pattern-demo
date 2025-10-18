package fi.sade25.daotask.invoker;

import fi.sade25.daotask.command.Command;

/** Invoker: holds a command and triggers it. */
public class RemoteButton {
    private Command command;
    private Command lastExecuted;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void press() {
        if (command == null) throw new IllegalStateException("No command set");
        command.execute();
        lastExecuted = command;
    }

    public void undo() {
        if (lastExecuted != null) lastExecuted.undo();
    }
}