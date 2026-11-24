
package evaluation;

public class ScenarioValidator {

    public void validate(Scenario scenario, int totalFloors) {

        for (VirtualRequest request : scenario.getRequests()) {
            validateRequest(request, totalFloors);
        }
    }

    public void validateRequest(VirtualRequest request, int totalFloors) {

        if (totalFloors < 3 || totalFloors > 200) {
            throw new IllegalArgumentException(
                "Building must have between 3 and 200 floors."
            );
        }

        if (request.getOriginFloor() < 0 ||
            request.getOriginFloor() >= totalFloors) {

            throw new IllegalArgumentException(
                "Invalid origin floor: " + request.getOriginFloor()
            );
        }

        if (request.getDestinationFloor() < 0 ||
            request.getDestinationFloor() >= totalFloors) {

            throw new IllegalArgumentException(
                "Invalid destination floor: " + request.getDestinationFloor()
            );
        }

        if (request.getOriginFloor() == request.getDestinationFloor()) {

            throw new IllegalArgumentException(
                "Origin and destination floors must be different."
            );
        }
    }
}

