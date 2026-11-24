package evaluation;

import java.io.PrintStream;
import java.util.Locale;
import java.util.Map;

public class EvaluationReport {

    public void print(EvaluationResult result) {
        print(result, System.out);
    }

    public void print(EvaluationResult result, PrintStream out) {
        out.println("=== Evaluation results ===");
        out.printf(Locale.ROOT, "Total requests:       %d%n", result.totalRequests());
        out.printf(Locale.ROOT, "Average wait time:    %.2f%n", result.averageWaitTime());
        out.printf(Locale.ROOT, "Maximum wait time:    %d%n", result.maxWaitTime());
        out.printf(Locale.ROOT, "95th pct wait time:   %d%n", result.p95WaitTime());
        out.printf(Locale.ROOT, "Average travel time:  %.2f%n", result.averageTravelTime());
        out.printf(Locale.ROOT, "Average total time:   %.2f%n", result.averageTotalTime());
        out.println("Requests per elevator:");
        for (Map.Entry<Character, Integer> entry : result.requestsPerElevator().entrySet()) {
            out.printf(Locale.ROOT, "  Elevator %c: %d%n", entry.getKey(), entry.getValue());
        }
    }
}
