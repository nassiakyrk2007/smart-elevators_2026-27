package evaluation;

import java.util.List;

public class Scenario {

    private String name;
    private String description;
    private List<VirtualRequest> requests;

    public Scenario(String name, String description, List<VirtualRequest> requests) {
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