package common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainSystemTest {

    @Test
    void testValidMainSystemConfiguration() {
        Main_system system = new Main_system(20, 4, 2, 3);
        assertEquals(20, system.getAll_floors());
        assertEquals(4, system.getAll_elevators());
        assertEquals(2, system.getSpeed());
        assertEquals(3, system.getDoor_duration());
    }

    @Test
    void testBoundaryFloors() {
        Main_system minFloors = new Main_system(3, 2, 1, 1);
        Main_system maxFloors = new Main_system(200, 20, 1, 1);
        assertEquals(3, minFloors.getAll_floors());
        assertEquals(200, maxFloors.getAll_floors());
    }

    @Test
    void testInvalidFloorsThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new Main_system(2, 4, 1, 2));
        assertThrows(IllegalArgumentException.class, () -> new Main_system(201, 4, 1, 2));
    }

    @Test
    void testInvalidElevatorsThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new Main_system(10, 1, 1, 2));
        assertThrows(IllegalArgumentException.class, () -> new Main_system(10, 21, 1, 2));
    }

    @Test
    void testInvalidSpeedAndDoorDurationThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new Main_system(10, 4, 0, 2));
        assertThrows(IllegalArgumentException.class, () -> new Main_system(10, 4, -5, 2));
        assertThrows(IllegalArgumentException.class, () -> new Main_system(10, 4, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> new Main_system(10, 4, 1, -1));
    }
}
