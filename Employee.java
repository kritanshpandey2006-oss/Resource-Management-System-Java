import java.io.Serializable;

public class Employee implements Serializable {
    private int empId;
    private String name;
    private String designation;
    private String department;
    private String contact;

    public Employee(int empId, String name, String designation,
                    String department, String contact) {
        this.empId = empId;
        this.name = name;
        this.designation = designation;
        this.department = department;
        this.contact = contact;
    }

    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return "ID: " + empId +
                ", Name: " + name +
                ", Designation: " + designation +
                ", Department: " + department +
                ", Contact: " + contact;
    }
}