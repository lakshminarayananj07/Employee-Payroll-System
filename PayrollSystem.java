import java.util.ArrayList;
import java.util.Scanner;

public class PayrollSystem {

    private ArrayList<Employee> employees = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Base Salary: ");
        double baseSalary = sc.nextDouble();

        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();

        Employee emp = new Employee(id, name, baseSalary, bonus);
        employees.add(emp);

        System.out.println("Employee added successfully!\n");
    }

    public void viewPayslip() {
        System.out.print("Enter Employee ID to generate payslip: ");
        int id = sc.nextInt();

        for (Employee emp : employees) {
            if (emp.getId() == id) {
                emp.printPayslip();
                return;
            }
        }

        System.out.println("Employee not found!\n");
    }

    public void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.\n");
            return;
        }

        for (Employee emp : employees) {
            System.out.println(emp.getId() + " - " + emp.getName());
        }
        System.out.println();
    }
}
