import java.io.Serializable;

public class LeaveRecord implements Serializable {

    private int empId;
    private String leaveType;
    private String startDate;
    private String endDate;
    private String status;

    public LeaveRecord(int empId, String leaveType,
                       String startDate, String endDate) {
        this.empId = empId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = "Pending";
    }

    public void approve() {
        status = "Approved";
    }

    public void reject() {
        status = "Rejected";
    }

    @Override
    public String toString() {
        return "Employee ID: " + empId +
                ", Leave Type: " + leaveType +
                ", Start: " + startDate +
                ", End: " + endDate +
                ", Status: " + status;
    }
}