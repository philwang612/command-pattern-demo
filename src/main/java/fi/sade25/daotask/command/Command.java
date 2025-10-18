package fi.sade25.daotask.command;


/** The Command interface in the Command pattern. */
public interface Command {
    void execute();
    default void undo() { /* optional */ }
}