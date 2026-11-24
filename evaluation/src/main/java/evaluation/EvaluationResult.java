package evaluation;

import java.util.Map;

public record EvaluationResult(
        int totalRequests,
        double averageWaitTime,
        long maxWaitTime,
        long p95WaitTime,
        double averageTravelTime,
        double averageTotalTime,
        Map<Character, Integer> requestsPerElevator) {
}