package Project;

public class RequestManager implements RequestManagement {

    private ServiceRequest[] requests;
    private int requestCount;

    public RequestManager() {
        requests = new ServiceRequest[100];
        requestCount = 0;
    }

    public int getRequestCount() {
        return requestCount;
    }

    public ServiceRequest getRequestAt(int index) {
        if (index >= 0 && index < requestCount) {
            return requests[index];
        } else {
            return null;
        }
    }

    @Override
    public void addRequest(ServiceRequest request) {

        if (request == null) {
            System.out.println("Invalid request.");
        } else if (requestCount == requests.length) {
            System.out.println("Cannot add more requests.");
        } else {

            boolean idExists = false;

            for (int i = 0; i < requestCount; i++) {
                if (requests[i].getRequestID() == request.getRequestID()) {
                    idExists = true;
                }
            }

            if (idExists) {
                System.out.println("Request ID already exists.");
            } else {

                boolean conflict = false;

                if (request instanceof RoomBookingRequest) {
                    RequestValidator validator = new RequestValidator();
                    conflict = validator.hasRoomConflict((RoomBookingRequest) request);
                }

                if (conflict) {
                    System.out.println("Room booking conflict or invalid time.");
                } else {
                    requests[requestCount] = request;
                    requestCount++;
                    System.out.println("Request added successfully.");
                }
            }
        }
    }

    @Override
    public ServiceRequest findRequestByID(int requestID) {

        for (int i = 0; i < requestCount; i++) {
            if (requests[i].getRequestID() == requestID) {
                return requests[i];
            }
        }

        return null;
    }

    public void displayAllRequests() {

        if (requestCount == 0) {
            System.out.println("No requests available.");
        } else {
            for (int i = 0; i < requestCount; i++) {
                displayRequestDetails(requests[i]);
            }
        }
    }

    public void displayRequestDetails(ServiceRequest request) {

        System.out.println("Request ID: " + request.getRequestID());
        System.out.println("Requester: " + request.getRequesterName());
        System.out.println("Type: " + request.getRequestType());
        System.out.println("Description: " + request.getDescription());
        System.out.println("Submission Date: " + request.getSubmissionDate());
        System.out.println("Priority: " + request.getPriority());
        System.out.println("Status: " + request.getStatus());
        System.out.println("Estimated Hours: " + request.calculateEstimatedHours());

        if (request instanceof RoomBookingRequest) {

            RoomBookingRequest room = (RoomBookingRequest) request;

            System.out.println("Room: " + room.getRoomName());
            System.out.println("Booking Date: " + room.getBookingDate());
            System.out.println("Start Time: " + room.getStartTime());
            System.out.println("Duration: " + room.getDurationMinutes() + " minutes");
        }

        else if (request instanceof EquipmentLoanRequest) {

            EquipmentLoanRequest equipment = (EquipmentLoanRequest) request;

            System.out.println("Equipment: " + equipment.getEquipmentName());
            System.out.println("Loan Date: " + equipment.getLoanDate());
            System.out.println("Return Date: " + equipment.getReturnDate());
        }

        else if (request instanceof TechnicalSupportRequest) {

            TechnicalSupportRequest technical = (TechnicalSupportRequest) request;

            System.out.println("Urgency: " + technical.getUrgencyLevel());
            System.out.println("Location: " + technical.getLocation());
        }
    }

    public void displayRequestDetails(int requestID) {

        ServiceRequest request = findRequestByID(requestID);

        if (request == null) {
            System.out.println("Request not found.");
        } else {
            displayRequestDetails(request);
        }
    }

    public void searchByRequesterName(String name) {

        boolean found = false;

        for (int i = 0; i < requestCount; i++) {
            if (requests[i].getRequesterName().equals(name)) {
                displayRequestDetails(requests[i]);
                found = true;
            }
        }

        if (found == false) {
            System.out.println("No requests found for this requester.");
        }
    }

    public void searchByType(String type) {

        boolean found = false;

        for (int i = 0; i < requestCount; i++) {
            if (requests[i].getRequestType().equals(type)) {
                displayRequestDetails(requests[i]);
                found = true;
            }
        }

        if (found == false) {
            System.out.println("No requests found for this type.");
        }
    }

    public void searchByPriority(String priority) {

        boolean found = false;

        for (int i = 0; i < requestCount; i++) {
            if (requests[i].getPriority().equals(priority)) {
                displayRequestDetails(requests[i]);
                found = true;
            }
        }

        if (found == false) {
            System.out.println("No requests found with this priority.");
        }
    }

    public void searchByStatus(String status) {

        boolean found = false;

        for (int i = 0; i < requestCount; i++) {
            if (requests[i].getStatus().equals(status)) {
                displayRequestDetails(requests[i]);
                found = true;
            }
        }

        if (found == false) {
            System.out.println("No requests found with this status.");
        }
    }

    @Override
    public void updateRequestStatus(int requestID, String newStatus) {

        ServiceRequest request = findRequestByID(requestID);

        if (request == null) {
            System.out.println("Request not found.");
        } else {

            String currentStatus = request.getStatus();

            if (currentStatus.equals("SUBMITTED")
                    && newStatus.equals("UNDER_REVIEW")) {

                request.setStatus("UNDER_REVIEW");
            }

            else if (currentStatus.equals("UNDER_REVIEW")
                    && newStatus.equals("APPROVED")) {

                if (request instanceof Approvable) {
                    Approvable approvableRequest = (Approvable) request;
                    approvableRequest.approve();
                } else {
                    System.out.println("This request cannot be approved.");
                }
            }

            else if (currentStatus.equals("UNDER_REVIEW")
                    && newStatus.equals("REJECTED")) {

                if (request instanceof Approvable) {
                    Approvable approvableRequest = (Approvable) request;
                    approvableRequest.reject();
                } else {
                    request.setStatus("REJECTED");
                }
            }

            else if (currentStatus.equals("APPROVED")
                    && newStatus.equals("COMPLETED")) {

                request.setStatus("COMPLETED");
            }

            else {
                System.out.println("Invalid status transition.");
            }

            if (request.getStatus().equals(newStatus)) {
                System.out.println("Request status updated successfully.");
            }
        }
    }

    @Override
    public void cancelRequest(int requestID) {

        ServiceRequest request = findRequestByID(requestID);

        if (request == null) {
            System.out.println("Request not found.");
        } else if (request.getStatus().equals("COMPLETED")
                || request.getStatus().equals("REJECTED")
                || request.getStatus().equals("CANCELLED")) {

            System.out.println("This request cannot be cancelled.");
        } else {
            request.setStatus("CANCELLED");
            System.out.println("Request cancelled successfully.");
        }
    }

    public void displayRequestSummary() {

        int roomBookings = 0;
        int equipmentLoans = 0;
        int technicalSupport = 0;

        int submitted = 0;
        int underReview = 0;
        int approved = 0;
        int rejected = 0;
        int completed = 0;
        int cancelled = 0;

        for (int i = 0; i < requestCount; i++) {

            ServiceRequest request = requests[i];

            if (request instanceof RoomBookingRequest) {
                roomBookings++;
            } else if (request instanceof EquipmentLoanRequest) {
                equipmentLoans++;
            } else if (request instanceof TechnicalSupportRequest) {
                technicalSupport++;
            }

            if (request.getStatus().equals("SUBMITTED")) {
                submitted++;
            } else if (request.getStatus().equals("UNDER_REVIEW")) {
                underReview++;
            } else if (request.getStatus().equals("APPROVED")) {
                approved++;
            } else if (request.getStatus().equals("REJECTED")) {
                rejected++;
            } else if (request.getStatus().equals("COMPLETED")) {
                completed++;
            } else if (request.getStatus().equals("CANCELLED")) {
                cancelled++;
            }
        }

        System.out.println("Request Summary");
        System.out.println("Total Requests: " + requestCount);

        System.out.println("Requests by Type:");
        System.out.println("Room Bookings: " + roomBookings);
        System.out.println("Equipment Loans: " + equipmentLoans);
        System.out.println("Technical Support: " + technicalSupport);

        System.out.println("Requests by Status:");
        System.out.println("Submitted: " + submitted);
        System.out.println("Under Review: " + underReview);
        System.out.println("Approved: " + approved);
        System.out.println("Rejected: " + rejected);
        System.out.println("Completed: " + completed);
        System.out.println("Cancelled: " + cancelled);
    }


    public class RequestValidator {

        public boolean hasRoomConflict(RoomBookingRequest newRequest) {

            int newStart = convertTimeToMinutes(newRequest.getStartTime());

            if (newStart == -1 || newRequest.getDurationMinutes() <= 0) {
                return true;
            }

            int newEnd = newStart + newRequest.getDurationMinutes();

            for (int i = 0; i < requestCount; i++) {

                if (requests[i] instanceof RoomBookingRequest) {

                    RoomBookingRequest existing = (RoomBookingRequest) requests[i];

                    if (existing.getStatus().equals("SUBMITTED")
                            || existing.getStatus().equals("UNDER_REVIEW")
                            || existing.getStatus().equals("APPROVED")) {

                        if (existing.getRoomName().equals(newRequest.getRoomName())
                                && existing.getBookingDate().equals(newRequest.getBookingDate())) {

                            int existingStart = convertTimeToMinutes(existing.getStartTime());

                            if (existingStart != -1) {

                                int existingEnd = existingStart
                                        + existing.getDurationMinutes();

                                if (newStart < existingEnd && existingStart < newEnd) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }

            return false;
        }

        private int convertTimeToMinutes(int time) {

            int hours = time / 100;
            int minutes = time % 100;

            if (hours < 0 || hours > 23 || minutes < 0 || minutes > 59) {
                return -1;
            }

            return hours * 60 + minutes;
        }
    }
}
