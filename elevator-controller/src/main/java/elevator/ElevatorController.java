package elevator;

import common.Direction_state;
import common.Main_system;
import common.Movement_state;

public class ElevatorController implements ElevatorUnit {

    private final ElevatorState state;
    private final Motor motor;
    private final DoorController doors;
    private final String name;
    private final EvaluationNotifier notifier;

    private Thread worker;

    public ElevatorController(String name, Main_system config) {
        this(name, config, EvaluationNotifier.DEFAULT_URL);
    }

    /** evaluationUrl == null -> δεν στέλνονται events (π.χ. για τεστ). */
    public ElevatorController(String name, Main_system config, String evaluationUrl) {
        if (config == null) {
            throw new IllegalArgumentException("Η διαμόρφωση (Main_system) δεν μπορεί να είναι null");
        }

        if (config.getAll_floors() < 1) {
            throw new IllegalArgumentException("Ο αριθμός ορόφων πρέπει να είναι θετικός");
        }
        if (config.getSpeed() <= 0) {
            throw new IllegalArgumentException("Η ταχύτητα πρέπει να είναι μεγαλύτερη από 0");
        }
        if (config.getDoor_duration() <= 0) {
            throw new IllegalArgumentException("Η διάρκεια θυρών πρέπει να είναι μεγαλύτερη από 0");
        }
        this.name = name;
        this.notifier = new EvaluationNotifier(evaluationUrl, name);
        this.state = new ElevatorState(name, config.getAll_floors());
        long floorTravelMs = Math.max(1, 1000L / config.getSpeed());
        long doorOpenMs = config.getDoor_duration() * 1000L;
        this.motor = new Motor(state, floorTravelMs);
        this.doors = new DoorController(state, doorOpenMs);
    }

    @Override
    public synchronized void start() {
        if (worker != null) {
            return;
        }
        worker = new Thread(this::run, "elevator-" + name);
        worker.setDaemon(true);
        worker.start();
    }

    @Override
    public synchronized void stop() {
        if (worker != null) {
            worker.interrupt();
            worker = null;
        }
    }

    @Override
    public void addStop(int floor) {
        state.addStop(floor);
    }

    @Override
    public void addTrip(int pickupFloor, int destinationFloor) {
        state.addTrip(pickupFloor, destinationFloor);
    }

    @Override
    public Movement_state getStatus() {
        return state.snapshot();
    }

    private void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                state.awaitStops();
                ElevatorState.Arrival arrival = state.arriveIfStop();
                if (arrival != null) {
                    for (int i = 0; i < arrival.dropoffs(); i++) {
                        notifier.notifyDropoff(arrival.floor());
                    }
                    for (int i = 0; i < arrival.pickups(); i++) {
                        notifier.notifyPickup(arrival.floor());
                    }
                    doors.openAndClose();
                    continue;
                }
                Direction_state dir = state.chooseDirection();
                if (dir != null) {
                    motor.moveOneFloor(dir);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
