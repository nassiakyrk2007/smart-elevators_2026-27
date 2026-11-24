
package evaluation;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ScenarioTest {

    @Test
    void testValidScenario() {

        List<VirtualRequest> requests = new ArrayList<>();
        requests.add(new VirtualRequest(1, 3));

        Scenario scenario = new Scenario(
            "Basic scenario",
            "One passenger from floor 1 to floor 3",
            requests
        );

        assertEquals("Basic scenario", scenario.getName());
        assertEquals(
            "One passenger from floor 1 to floor 3",
            scenario.getDescription()
        );
        assertEquals(1, scenario.getRequests().size());
    }

    @Test
    void testEmptyScenarioName() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Scenario("", "Description", new ArrayList<>())
        );
    }

    @Test
    void testEmptyScenarioDescription() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Scenario("Scenario", "", new ArrayList<>())
        );
    }

    @Test
    void testNullRequests() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Scenario("Scenario", "Description", null)
        );
    }

}
