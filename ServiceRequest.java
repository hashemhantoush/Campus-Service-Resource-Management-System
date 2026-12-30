package Project;

public abstract class ServiceRequest {

    private int requestID;
    private String requesterName;
    private String description;
    private String submissionDate;
    private String priority;
    private String status;

    public ServiceRequest(int requestID, String requesterName,
                         String description, String submissionDate,
                         String priority) {

        this.requestID = requestID;
        this.requesterName = requesterName;
        this.description = description;
        this.submissionDate = submissionDate;
        this.priority = priority;
        this.status = "SUBMITTED";
    }

    public int getRequestID() {
        return requestID;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public String getDescription() {
        return description;
    }

    public String getSubmissionDate() {
        return submissionDate;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract String getRequestType();

    public abstract double calculateEstimatedHours();
}
