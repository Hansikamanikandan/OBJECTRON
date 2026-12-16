import java.util.Scanner;

class Employee {
    private int employeeId;
    private String employeeName;
    private double basicSalary;

    Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    double calculateGrossPay() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;
        return basicSalary + hra + da;
    }

    double calculateNetPay() {
        double professionalTax = 200.0;
        double deduction = basicSalary * 0.05;
        return calculateGrossPay() - deduction - professionalTax;
    }

    void displayRecord() {
        System.out.println("\\nEmployee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.printf("Basic Salary  : %.2f%n", basicSalary);
        System.out.printf("Gross Pay     : %.2f%n", calculateGrossPay());
        System.out.printf("Net Pay       : %.2f%n", calculateNetPay());
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of employees must be positive.");
            sc.close();
            return;
        }

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\\nEnter employee " + (i + 1) + " details");
            System.out.print("Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Employee name: ");
            String name = sc.nextLine();
            System.out.print("Basic salary: ");
            double salary = sc.nextDouble();

            while (salary < 0) {
                System.out.print("Salary cannot be negative. Enter again: ");
                salary = sc.nextDouble();
            }
            employees[i] = new Employee(id, name, salary);
        }

        System.out.println("\\n========== EMPLOYEE PAYROLL RECORDS ==========");
        for (Employee employee : employees) {
            employee.displayRecord();
        }

        sc.close();
    }
}
