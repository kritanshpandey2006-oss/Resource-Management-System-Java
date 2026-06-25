import java.io.Serializable;

public class Attendance implements Serializable {
    private int empId;
    private String date;
    private String status;

    public Attendance(int empId, String date, String status) {
        this.empId = empId;
        this.date = date;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Employee ID: " + empId +
                ", Date: " + date +
                ", Status: " + status;
    }
}