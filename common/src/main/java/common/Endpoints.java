package common;

public final class Endpoints {
    private Endpoints() {}

    public static final String CALLS = "/calls";

    public static final String ELEVATORS_ROOT = "/elevators/";
    public static final String ACTION_STATE = "state";
    public static final String ACTION_COMMANDS = "commands";

    public static String statePath(String elevatorId) {
        return ELEVATORS_ROOT + elevatorId + "/" + ACTION_STATE;
    }

    public static String commandsPath(String elevatorId) {
        return ELEVATORS_ROOT + elevatorId + "/" + ACTION_COMMANDS;
    }
}