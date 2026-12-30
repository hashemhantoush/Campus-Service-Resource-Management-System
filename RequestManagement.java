package Project;

public interface RequestManagement {

    void addRequest(ServiceRequest request);

    ServiceRequest findRequestByID(int requestID);

    void updateRequestStatus(int requestID, String newStatus);

    void cancelRequest(int requestID);
}
