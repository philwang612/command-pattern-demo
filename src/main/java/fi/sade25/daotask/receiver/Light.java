package fi.sade25.daotask.receiver;

/** Receiver: a simple light with on/off behavior. */
public class Light {
    private final String location;
    private boolean on;

    public Light(String location) {
        this.location = location;
    }

    public void on() {
        on = true;
        System.out.println(location + " light is ON");
    }

    public void off() {
        on = false;
        System.out.println(location + " light is OFF");
    }

    public boolean isOn() {
        return on;
    }

    public String getLocation() {
        return location;
    }
}