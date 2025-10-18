package fi.sade25.daotask.concrete;

import fi.sade25.daotask.command.Command;
import fi.sade25.daotask.receiver.Light;

/** Concrete Command to turn a Light off. */
public class LightOffCommand implements Command {
    private final Light light;
    public LightOffCommand(Light light) { this.light = light; }
    @Override public void execute() { light.off(); }
    @Override public void undo() { light.on(); }
}