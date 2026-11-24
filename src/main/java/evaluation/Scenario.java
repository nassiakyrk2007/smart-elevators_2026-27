package evaluation;

import java.util.List;

public class Scenario {

    private String name;
    private String description;
    private List<VirtualRequest> requests;

    
public Scenario(String name, String description, List<VirtualRequest> requests) {

    if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Scenario name cannot be empty.");
    }

    if (description == null || description.isBlank()) {
        throw new IllegalArgumentException("Scenario description cannot be empty.");
    }

    if (requests == null) {
        throw new IllegalArgumentException("Requests list cannot be null.");
    }

    this.name = name;
    this.description = description;
    this.requests = requests;
}
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<VirtualRequest> getRequests() {
        return requests;
    }

}