package gr.smartelevators;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import gr.smartelevators.controller.UserController;
import org.junit.jupiter.api.Test;

public class UserControllerTest {

    private final UserController controller = new UserController(20);

    @Test
    public void acceptsTopFloor() {
        assertEquals(19, controller.createRequest(0, 19).getDestination());
    }

    @Test
    public void rejectsFloorOutsideBuilding() {
        assertThrows(IllegalArgumentException.class, () -> controller.createRequest(0, 20));
    }

    @Test
    public void rejectsSameFloor() {
        assertThrows(IllegalArgumentException.class, () -> controller.createRequest(3, 3));
    }
}
