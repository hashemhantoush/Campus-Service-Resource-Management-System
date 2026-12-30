package Project;

public class TechnicalSupportRequest extends ServiceRequest {

    private String urgencyLevel;
    private String location;

    public TechnicalSupportRequest(int requestID, String requesterName,
                                   String description, String submissionDate,
                                   String priority, String urgencyLevel,
                                   String location) {

        super(requestID, requesterName, description, submissionDate, priority);

        this.urgencyLevel = urgencyLevel;
        this.location = location;
    }

    public String getUrgencyLevel() {
        return urgencyLevel;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String getRequestType() {
        return "Technical Support";
    }

    @Override
    public double calculateEstimatedHours() {
        return 1.0;
    }
}