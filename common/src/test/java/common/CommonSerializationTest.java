package common;

import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CommonSerializationTest {

    private final Gson gson = new Gson();

    @Test
    void testPassengerCommunicationJson() {
        Passenger_communication original = new Passenger_communication(1, 10, 1700000000L);
        String json = gson.toJson(original);
        Passenger_communication restored = gson.fromJson(json, Passenger_communication.class);

        assertEquals(1, restored.getCurrent_floor());
        assertEquals(10, restored.getDestination());
        assertEquals(1700000000L, restored.getRequest_time());
    }

    @Test
    void testPassengerResponseJson() {
        Passenger_response original = new Passenger_response("B", 15);
        String json = gson.toJson(original);
        Passenger_response restored = gson.fromJson(json, Passenger_response.class);

        assertEquals("B", restored.getElevator_name());
        assertEquals(15, restored.getWait_duration());
    }

    @Test
    void testMovementStateJson() {
        Movement_state original = new Movement_state("A", 3, Direction_state.UP, false, List.of(5, 8));
        String json = gson.toJson(original);
        Movement_state restored = gson.fromJson(json, Movement_state.class);

        assertEquals("A", restored.getElevator_name());
        assertEquals(3, restored.getCurrent_floor());
        assertEquals(Direction_state.UP, restored.getDirection_state());
        assertFalse(restored.openDoors());
        assertEquals(List.of(5, 8), restored.getStopsToEnd());
    }

    @Test
    void testSystemCommandJson() {
        System_command original = new System_command(2, 9);
        String json = gson.toJson(original);
        System_command restored = gson.fromJson(json, System_command.class);

        assertEquals(2, restored.getStartingfloor());
        assertEquals(9, restored.getEndingfloor());
    }

    @Test
    void testStatusOfImportanceJson() {
        Status_of_importance original = new Status_of_importance("C", 7, 1700000050L, Elevator_status.ARRIVAL_AT_DESTINATION);
        String json = gson.toJson(original);
        Status_of_importance restored = gson.fromJson(json, Status_of_importance.class);

        assertEquals("C", restored.getElevator_name());
        assertEquals(7, restored.getFloor());
        assertEquals(1700000050L, restored.getTimestamp());
        assertEquals(Elevator_status.ARRIVAL_AT_DESTINATION, restored.getElevator_status());
    }
}