
package evaluation;

public class EvaluationReport {

    public void display(ScenarioResults results) {

        System.out.println();
        System.out.println("========== EVALUATION REPORT ==========");

        System.out.println("Scenario: " + results.getScenarioName());
        System.out.println("Total requests: " + results.getTotalRequests());
        System.out.println("Valid requests: " + results.getValidRequests());
        System.out.println("Invalid requests: " + results.getInvalidRequests());

        System.out.println("=======================================");
    }
}
