package fi.sade25.daotask.concrete;

import fi.sade25.daotask.command.Command;
import fi.sade25.daotask.receiver.Light;

/** Concrete Command to turn a Light on. */
public class LightOnCommand implements Command {
    private final Light light;
    public LightOnCommand(Light light) { this.light = light; }
    @Override public void execute() { light.on(); }
    @Override public void undo() { light.off(); }
}