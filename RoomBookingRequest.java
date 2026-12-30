package Project;

public class RoomBookingRequest extends ServiceRequest implements Approvable {

    private String roomName;
    private String bookingDate;
    private int startTime;
    private int durationMinutes;

    public RoomBookingRequest(int requestID, String requesterName,
                              String description, String submissionDate,
                              String priority, String roomName,
                              String bookingDate, int startTime,
                              int durationMinutes) {

        super(requestID, requesterName, description, submissionDate, priority);

        this.roomName = roomName;
        this.bookingDate = bookingDate;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public int getStartTime() {
        return startTime;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public String getRequestType() {
        return "Room Booking";
    }

    @Override
    public double calculateEstimatedHours() {
        return 3.0;
    }

    @Override
    public void approve() {
        setStatus("APPROVED");
    }

    @Override
    public void reject() {
        setStatus("REJECTED");
    }
}
