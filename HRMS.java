import java.util.*;

public class HRMS {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Employee> employees = new ArrayList<>();
    static ArrayList<Attendance> attendanceList = new ArrayList<>();
    static ArrayList<LeaveRecord> leaveList = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("===== HRMS LOGIN =====");

        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if (!Authentication.login(user, pass)) {
            System.out.println("Invalid Credentials!");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== HRMS MENU =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Record Attendance");
            System.out.println("6. Apply Leave");
            System.out.println("7. View Leave Records");
            System.out.println("8. Search Employee");
            System.out.println("9. Generate Report");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    updateEmployee();
                    break;

                case 4:
                    deleteEmployee();
                    break;

                case 5:
                    recordAttendance();
                    break;

                case 6:
                    applyLeave();
                    break;

                case 7:
                    viewLeaves();
                    break;

                case 8:
                    searchEmployee();
                    break;

                case 9:
                    generateReport();
                    break;

                case 0:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 0);
    }

    static void addEmployee() {

        System.out.print("Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Designation: ");
        String des = sc.nextLine();

        System.out.print("Department: ");
        String dept = sc.nextLine();

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        employees.add(new Employee(id, name, des, dept, contact));

        System.out.println("Employee Added Successfully.");
    }

    static void viewEmployees() {
        for(Employee e : employees)
            System.out.println(e);
    }

    static void updateEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for(Employee e : employees) {

            if(e.getEmpId() == id) {

                System.out.print("New Designation: ");
                String des = sc.nextLine();

                System.out.print("New Contact: ");
                String contact = sc.nextLine();

                e.setDesignation(des);
                e.setContact(contact);

                System.out.println("Updated Successfully");
                return;
            }
        }

        System.out.println("Employee Not Found");
    }

    static void deleteEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Iterator<Employee> itr = employees.iterator();

        while(itr.hasNext()) {

            Employee e = itr.next();

            if(e.getEmpId() == id) {
                itr.remove();
                System.out.println("Deleted Successfully");
                return;
            }
        }

        System.out.println("Employee Not Found");
    }

    static void recordAttendance() {

        System.out.print("Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Date (DD/MM/YYYY): ");
        String date = sc.nextLine();

        System.out.print("Status (Present/Absent/Leave): ");
        String status = sc.nextLine();

        attendanceList.add(
            new Attendance(id, date, status));

        System.out.println("Attendance Recorded.");
    }

    static void applyLeave() {

        System.out.print("Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Leave Type: ");
        String type = sc.nextLine();

        System.out.print("Start Date: ");
        String start = sc.nextLine();

        System.out.print("End Date: ");
        String end = sc.nextLine();

        leaveList.add(
            new LeaveRecord(id, type, start, end));

        System.out.println("Leave Request Submitted.");
    }

    static void viewLeaves() {

        for(LeaveRecord l : leaveList)
            System.out.println(l);
    }

    static void searchEmployee() {

        sc.nextLine();

        System.out.print("Enter Name or Department: ");
        String key = sc.nextLine().toLowerCase();

        for(Employee e : employees) {

            if(e.getName().toLowerCase().contains(key)
                    || e.getDepartment().toLowerCase().contains(key))
                System.out.println(e);
        }
    }

    static void generateReport() {

        System.out.println("\n===== REPORT =====");
        System.out.println("Total Employees : "
                + employees.size());

        System.out.println("Attendance Records : "
                + attendanceList.size());

        System.out.println("Leave Requests : "
                + leaveList.size());
    }
}