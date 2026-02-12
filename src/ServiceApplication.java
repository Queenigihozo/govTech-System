public class ServiceApplication {

    private String id;
    private String citizen;
    private String governmentService;
    private String status;

    public ServiceApplication(String id, String citizen, String governmentService) {
        this.id = id;
        this.citizen = citizen;
        this.governmentService = governmentService;
        this.status = "PENDING";
    }

    public String getId() {
        return id;
    }

    public String getCitizen() {
        return citizen;
    }

    public String getGovernmentService() {
        return governmentService;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Citizen: " + citizen +
                " | Service: " + governmentService +
                " | Status: " + status;
    }
}
