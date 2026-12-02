package evaluation;

public record TelemetryEvent(
        String scenarioName,
        int requestId,
        int originFloor,
        int destinationFloor,
        String elevatorId,
        long requestTime,
        long pickupTime,
        long arrivalTime) {

    public long waitTime() {
        return pickupTime - requestTime;
    }

    public long travelTime() {
        return arrivalTime - pickupTime;
    }

    public long totalTime() {
        return arrivalTime - requestTime;
    }
}