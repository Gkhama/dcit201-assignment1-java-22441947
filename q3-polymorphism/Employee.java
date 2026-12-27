// my name: Georgeo Khama
// student id: 22441947
// question 3 - polymorphism
public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() { return name; }
    public String getStaffId() { return staffId; }
    public double getMonthlySalary() { return monthlySalary; }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        // use getRole() and calculatePay() so subclasses show their own values
        return "ID: " + staffId + " | Name: " + name + " | Role: " + getRole()
             + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }
}