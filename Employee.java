public class Employee {
    private int id;
    private String name;
    private double baseSalary;
    private double bonus;

    public Employee(int id, String name, double baseSalary, double bonus) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    public void printPayslip() {
        System.out.println("----- PAYSLIP -----");
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Base Salary: ₹" + baseSalary);
        System.out.println("Bonus: ₹" + bonus);
        System.out.println("Total Salary: ₹" + calculateTotalSalary());
        System.out.println("-------------------");
    }
}
