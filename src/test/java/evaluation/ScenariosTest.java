package evaluation;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScenariosTest {

    @Test
    void testAllScenariosAreCreated() {

        List<Scenario> scenarios = Scenarios.createAll();

        assertEquals(7, scenarios.size());
    }
    @Test
void testAllScenariosHaveRequests() {

    List<Scenario> scenarios = Scenarios.createAll();

    for (Scenario scenario : scenarios) {
        assertEquals(false, scenario.getRequests().isEmpty());
    }

}
@Test
void testBoundaryFloorRequests() {

    List<Scenario> scenarios = Scenarios.createAll();

    Scenario lowestToHighest = scenarios.get(4);
    Scenario highestToLowest = scenarios.get(5);

    assertEquals(0, lowestToHighest.getRequests().get(0).getOriginFloor());
    assertEquals(199, lowestToHighest.getRequests().get(0).getDestinationFloor());

    assertEquals(199, highestToLowest.getRequests().get(0).getOriginFloor());
    assertEquals(0, highestToLowest.getRequests().get(0).getDestinationFloor());
}

}