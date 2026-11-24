package gr.smartelevators.model;

public class FloorResponse {
    private String selectedElevetor;
    private String status;

    public FloorResponse(String selectedElevator, String status) {
        this.selectedElevetor = selectedElevator;
        this.status = status;
    }

    public String getselectedElevetor() {
        return selectedElevetor;
    }

    public String getstatus() {
        return status;
    }
}
