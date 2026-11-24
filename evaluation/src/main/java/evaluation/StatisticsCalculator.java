package evaluation;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class StatisticsCalculator {

    public EvaluationResult calculate(List<TelemetryEvent> events) {
        if (events == null || events.isEmpty()) {
            return new EvaluationResult(0, 0, 0, 0, 0, 0, Map.of());
        }

        double averageWait = events.stream()
                .mapToLong(TelemetryEvent::waitTime).average().orElse(0);
        long maxWait = events.stream()
                .mapToLong(TelemetryEvent::waitTime).max().orElse(0);
        double averageTravel = events.stream()
                .mapToLong(TelemetryEvent::travelTime).average().orElse(0);
        double averageTotal = events.stream()
                .mapToLong(TelemetryEvent::totalTime).average().orElse(0);

        List<Long> sortedWaits = events.stream()
                .map(TelemetryEvent::waitTime).sorted().toList();
        long p95Wait = percentile(sortedWaits, 95);

        Map<Character, Integer> perElevator = new TreeMap<>();
        for (TelemetryEvent event : events) {
            perElevator.merge(event.elevatorId(), 1, Integer::sum);
        }

        return new EvaluationResult(events.size(), averageWait, maxWait,
                p95Wait, averageTravel, averageTotal, perElevator);
    }

    private long percentile(List<Long> sortedValues, int percent) {
        int rank = (int) Math.ceil(percent / 100.0 * sortedValues.size());
        return sortedValues.get(Math.max(rank - 1, 0));
    }
}