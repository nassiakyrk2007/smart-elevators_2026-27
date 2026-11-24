
package evaluation;

import java.util.List;

public class EvaluationMain {

    public static void main(String[] args) {

        int totalFloors = 200;

        ScenarioRunner runner = new ScenarioRunner();
        EvaluationReport report = new EvaluationReport();

        List<Scenario> scenarios = Scenarios.createAll();

        System.out.println("SMART ELEVATORS - EVALUATION SYSTEM");
        System.out.println("Building floors: " + totalFloors);

        for (Scenario scenario : scenarios) {

            ScenarioResults results = runner.run(scenario, totalFloors);

            report.display(results);
        }

        System.out.println();
        System.out.println("All scenarios completed.");
    }
}
