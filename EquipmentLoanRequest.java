package Project;

public class EquipmentLoanRequest extends ServiceRequest implements Approvable {

    private String equipmentName;
    private String loanDate;
    private String returnDate;

    public EquipmentLoanRequest(int requestID, String requesterName,
                                String description, String submissionDate,
                                String priority, String equipmentName,
                                String loanDate, String returnDate) {

        super(requestID, requesterName, description, submissionDate, priority);

        this.equipmentName = equipmentName;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getLoanDate() {
        return loanDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    @Override
    public String getRequestType() {
        return "Equipment Loan";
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