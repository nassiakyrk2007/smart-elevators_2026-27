
package evaluation;

import java.util.ArrayList;
import java.util.List;

public class Scenarios {

    private Scenarios() {
    }

    public static List<Scenario> createAll() {

        List<Scenario> scenarios = new ArrayList<>();

        List<VirtualRequest> requests1 = new ArrayList<>();
        requests1.add(new VirtualRequest(1, 3));

        scenarios.add(new Scenario(
            "Single passenger",
            "One passenger travels from floor 1 to floor 3",
            requests1
        ));

        List<VirtualRequest> requests2 = new ArrayList<>();
        requests2.add(new VirtualRequest(1, 5));
        requests2.add(new VirtualRequest(3, 8));

        scenarios.add(new Scenario(
            "Two passengers",
            "Two passengers request different destinations from different floors",
            requests2
        ));

        List<VirtualRequest> requests3 = new ArrayList<>();
        requests3.add(new VirtualRequest(1, 10));
        requests3.add(new VirtualRequest(3, 10));
        requests3.add(new VirtualRequest(5, 10));

scenarios.add(new Scenario(
    "Same destination",
    "Multiple passengers request the same destination from different floors",
    requests3
));

List<VirtualRequest> requests4 = new ArrayList<>();
requests4.add(new VirtualRequest(2, 8));
requests4.add(new VirtualRequest(4, 12));
requests4.add(new VirtualRequest(6, 15));
requests4.add(new VirtualRequest(8, 20));

scenarios.add(new Scenario(
    "Simultaneous requests",
    "Multiple passengers request an elevator at the same time",
    requests4
));

// Scenario 5: Lowest to highest floor
List<VirtualRequest> requests5 = new ArrayList<>();
requests5.add(new VirtualRequest(0, 199));

scenarios.add(new Scenario(
    "Lowest to highest floor",
    "A passenger travels from the lowest floor (0) to the highest floor (199)",
    requests5
));

List<VirtualRequest> requests6 = new ArrayList<>();
requests6.add(new VirtualRequest(199, 0));

scenarios.add(new Scenario(
    "Highest to lowest floor",
    "A passenger travels from the highest floor (199) to the lowest floor (0)",
    requests6
));

List<VirtualRequest> requests7 = new ArrayList<>();
requests7.add(new VirtualRequest(2, 15));
requests7.add(new VirtualRequest(10, 35));
requests7.add(new VirtualRequest(25, 5));
requests7.add(new VirtualRequest(80, 120));
requests7.add(new VirtualRequest(150, 199));

scenarios.add(new Scenario(
    "Multiple destinations",
    "Multiple passengers request different destinations",
    requests7
));
        return scenarios;
    }

}
