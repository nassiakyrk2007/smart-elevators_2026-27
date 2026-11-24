
package evaluation;

public class ScenarioRunner {

    private final ScenarioValidator validator;

    public ScenarioRunner() {
        this.validator = new ScenarioValidator();
    }

    public ScenarioResults run(Scenario scenario, int totalFloors) {

        ScenarioResults results = new ScenarioResults(scenario.getName());

        System.out.println("================================");
        System.out.println("Running scenario: " + scenario.getName());
        System.out.println(scenario.getDescription());
        System.out.println("--------------------------------");

        for (VirtualRequest request : scenario.getRequests()) {

            System.out.println(
                "Passenger request: From floor "
                + request.getOriginFloor()
                + " to floor "
                + request.getDestinationFloor()
            );

            try {
                validator.validateRequest(request, totalFloors);
                results.addValidRequest();
                System.out.println("Request status: VALID");

            } catch (IllegalArgumentException e) {
                results.addInvalidRequest();
                System.out.println("Request status: INVALID");
                System.out.println("Reason: " + e.getMessage());
            }
        }

        System.out.println("Scenario completed.");
        System.out.println("================================");

        return results;
    }
}
