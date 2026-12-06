package elevator;

import common.Direction_state;
import common.Movement_state;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class ElevatorState {

    private final String name;
    private final int floors;

    private int currentFloor = 0;
    private Direction_state direction = Direction_state.IMMOBILE;
    private boolean doorsOpen = false;

    private final TreeSet<Integer> stops = new TreeSet<>();

    private final List<int[]> pending = new ArrayList<>();

    // προορισμοί επιβατών που έχουν ήδη επιβιβαστεί (ένα στοιχείο ανά επιβάτη, επιτρέπονται διπλότυπα)
    private final List<Integer> onboard = new ArrayList<>();

    /** Τι έγινε όταν ο ανελκυστήρας έφτασε σε όροφο στάσης: πόσοι επιβάτες μπήκαν και πόσοι βγήκαν. */
    public record Arrival(int floor, int pickups, int dropoffs) {}

    public ElevatorState(String name, int floors) {
        this.name = name;
        this.floors = floors;
    }

    private void checkFloor(int floor) {
        if (floor < 0 || floor >= floors) {
            throw new IllegalArgumentException(
                    "Ο όροφος " + floor + " είναι εκτός ορίων (0-" + (floors - 1) + ")");
        }
    }

    public synchronized void addStop(int floor) {
        checkFloor(floor);
        if (floor == currentFloor && doorsOpen) {
            return;
        }
        stops.add(floor);
        notifyAll();
    }

    public synchronized void addTrip(int pickupFloor, int destinationFloor) {
        checkFloor(pickupFloor);
        checkFloor(destinationFloor);
        if (pickupFloor == destinationFloor) {
            throw new IllegalArgumentException("Ο όροφος παραλαβής και ο προορισμός είναι ίδιοι");
        }
        if (pickupFloor == currentFloor && doorsOpen) {
            stops.add(destinationFloor);
            onboard.add(destinationFloor);
        } else {
            stops.add(pickupFloor);
            pending.add(new int[]{pickupFloor, destinationFloor});
        }
        notifyAll();
    }

    public synchronized void awaitStops() throws InterruptedException {
        while (stops.isEmpty()) {
            direction = Direction_state.IMMOBILE;
            wait();
        }
    }

    /**
     * Αν ο ανελκυστήρας βρίσκεται σε όροφο στάσης, τον αφαιρεί από τις στάσεις και επιστρέφει
     * τι έγινε εκεί (παραλαβές/αποβιβάσεις). Αλλιώς επιστρέφει null.
     */
    public synchronized Arrival arriveIfStop() {
        if (!stops.remove(currentFloor)) {
            return null;
        }
        int dropoffs = 0;
        Iterator<Integer> out = onboard.iterator();
        while (out.hasNext()) {
            if (out.next() == currentFloor) {
                out.remove();
                dropoffs++;
            }
        }
        int pickups = 0;
        Iterator<int[]> it = pending.iterator();
        while (it.hasNext()) {
            int[] trip = it.next();
            if (trip[0] == currentFloor) {
                stops.add(trip[1]);
                onboard.add(trip[1]);
                it.remove();
                pickups++;
            }
        }
        if (stops.isEmpty()) {
            direction = Direction_state.IMMOBILE;
        }
        return new Arrival(currentFloor, pickups, dropoffs);
    }

    public synchronized Direction_state chooseDirection() {
        Integer up = stops.higher(currentFloor);
        Integer down = stops.lower(currentFloor);
        if (up == null && down == null) {
            return null;
        }
        Direction_state chosen;
        if (direction == Direction_state.UP && up != null) {
            chosen = Direction_state.UP;
        } else if (direction == Direction_state.DOWN && down != null) {
            chosen = Direction_state.DOWN;
        } else if (up == null) {
            chosen = Direction_state.DOWN;
        } else if (down == null) {
            chosen = Direction_state.UP;
        } else {
            chosen = (up - currentFloor <= currentFloor - down) ? Direction_state.UP : Direction_state.DOWN;
        }
        direction = chosen;
        return chosen;
    }

    public synchronized void stepFloor(Direction_state dir) {
        if (dir == Direction_state.UP && currentFloor < floors - 1) {
            currentFloor++;
        } else if (dir == Direction_state.DOWN && currentFloor > 0) {
            currentFloor--;
        }
    }

    public synchronized void setDoorsOpen(boolean open) {
        this.doorsOpen = open;
    }

    public synchronized Movement_state snapshot() {
        return new Movement_state(name, currentFloor, direction, doorsOpen, orderedStops());
    }

    private List<Integer> orderedStops() {
        List<Integer> result = new ArrayList<>();
        if (direction == Direction_state.DOWN) {
            result.addAll(stops.headSet(currentFloor, true).descendingSet());
            result.addAll(stops.tailSet(currentFloor, false));
        } else {
            result.addAll(stops.tailSet(currentFloor, true));
            result.addAll(stops.headSet(currentFloor, false).descendingSet());
        }
        for (int[] trip : pending) {
            if (!result.contains(trip[1])) {
                result.add(trip[1]);
            }
        }
        return result;
    }
}
