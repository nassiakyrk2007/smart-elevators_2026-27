
package evaluation;

public class ScenarioResults {

    private String scenarioName;
    private int totalRequests;
    private int validRequests;
    private int invalidRequests;

    public ScenarioResults(String scenarioName) {
        this.scenarioName = scenarioName;
        this.totalRequests = 0;
        this.validRequests = 0;
        this.invalidRequests = 0;
    }

    public void addValidRequest() {
        totalRequests++;
        validRequests++;
    }

    public void addInvalidRequest() {
        totalRequests++;
        invalidRequests++;
    }

    public String getScenarioName() {
        return scenarioName;
    }

    public int getTotalRequests() {
        return totalRequests;
    }

    public int getValidRequests() {
        return validRequests;
    }

    public int getInvalidRequests() {
        return invalidRequests;
    }
}
