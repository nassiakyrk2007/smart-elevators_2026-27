package elevator;

public class DoorController {

    private final ElevatorState state;
    private final long doorOpenMs;

    public DoorController(ElevatorState state, long doorOpenMs) {
        this.state = state;
        this.doorOpenMs = doorOpenMs;
    }

    public void openAndClose() throws InterruptedException {
        state.setDoorsOpen(true);
        try {
            Thread.sleep(doorOpenMs);
        } finally {
            state.setDoorsOpen(false);
        }
    }
}
