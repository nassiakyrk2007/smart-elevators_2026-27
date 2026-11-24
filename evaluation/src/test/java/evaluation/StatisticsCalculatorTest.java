package evaluation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatisticsCalculatorTest {

    private final StatisticsCalculator calculator = new StatisticsCalculator();

    private List<TelemetryEvent> sampleEvents() {
        return List.of(
                new TelemetryEvent("test", 1, 0, 5, 'A', 0, 10, 30),   // wait 10, travel 20
                new TelemetryEvent("test", 2, 0, 8, 'A', 0, 20, 50),   // wait 20, travel 30
                new TelemetryEvent("test", 3, 2, 6, 'B', 5, 35, 55));  // wait 30, travel 20
    }

    @Test
    void calculatesWaitTimes() {
        EvaluationResult result = calculator.calculate(sampleEvents());
        assertEquals(3, result.totalRequests());
        assertEquals(20.0, result.averageWaitTime(), 0.001);
        assertEquals(30, result.maxWaitTime());
        assertEquals(30, result.p95WaitTime());
    }

    @Test
    void calculatesTravelAndTotalTimes() {
        EvaluationResult result = calculator.calculate(sampleEvents());
        assertEquals(70.0 / 3, result.averageTravelTime(), 0.001);
        assertEquals(130.0 / 3, result.averageTotalTime(), 0.001);
    }

    @Test
    void countsRequestsPerElevator() {
        EvaluationResult result = calculator.calculate(sampleEvents());
        assertEquals(2, result.requestsPerElevator().get('A'));
        assertEquals(1, result.requestsPerElevator().get('B'));
    }

    @Test
    void handlesEmptyList() {
        EvaluationResult result = calculator.calculate(List.of());
        assertEquals(0, result.totalRequests());
        assertTrue(result.requestsPerElevator().isEmpty());
    }
}
