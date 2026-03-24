import java.util.*;

abstract class Employee {
    protected int empId;
    protected String empName;

    // Constructor
    public Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    // Abstract Methods
    abstract void inputDetail(Scanner sc);
    abstract double calculateSalary();

    public void displayInfo() {
        System.out.println("-----------Employee Detail-------");
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + empName);
    }
}

class PermanentEmployee extends Employee {
    private double basicSalary, allowance;

    public PermanentEmployee(int empId, String empName) {
        super(empId, empName);
    }

    @Override
    public void inputDetail(Scanner sc) {
        System.out.print("Enter Basic Salary : $");
        basicSalary = sc.nextDouble();
        System.out.print("Enter Allowance    : $");
        allowance = sc.nextDouble();
    }

    @Override
    public double calculateSalary() {
        return basicSalary + allowance;
    }
}

class VisitingEmployee extends Employee {
    private int workedHours;
    private double hourlyRate;

    public VisitingEmployee(int empId, String empName) {
        super(empId, empName);
    }

    @Override
    public void inputDetail(Scanner sc) {
        System.out.print("Enter Hourly Rate : $");
        hourlyRate = sc.nextDouble();
        System.out.print("Enter Worked Hours : ");
        workedHours = sc.nextInt();
    }

    @Override
    public double calculateSalary() {
        return workedHours * hourlyRate;
    }
}

public class EmployeeEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char op = 'y'; // Initialize to 'y' so the loop runs at least once

        do {
            System.out.println("\nSelect Employee Type:");
            System.out.println("1. Permanent Employee");
            System.out.println("2. Visiting Employee");
            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            Employee employee = null;

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID   : ");
                    int pId = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Employee Name : ");
                    String pName = sc.nextLine();
                    employee = new PermanentEmployee(pId, pName);
                    employee.inputDetail(sc);
                    break;

                case 2:
                    System.out.print("Enter Employee ID   : ");
                    int vId = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Employee Name : ");
                    String vName = sc.nextLine();
                    employee = new VisitingEmployee(vId, vName);
                    employee.inputDetail(sc);
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
                    continue;
            }

            // Display employee info
            double salary = employee.calculateSalary();
            employee.displayInfo();
            System.out.printf("Calculated Salary: $%.2f\n", salary);

            System.out.print("Do you want to continue (y/n)? ");
            op = sc.next().charAt(0);

        } while (op == 'y' || op == 'Y');

        sc.close();
    }
}