import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        PayrollSystem payroll = new PayrollSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== Employee Payroll System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Generate Payslip");
            System.out.println("3. View All Employees");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    payroll.addEmployee();
                    break;

                case 2:
                    payroll.viewPayslip();
                    break;

                case 3:
                    payroll.viewAllEmployees();
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.\n");
            }
        }
    }
}
