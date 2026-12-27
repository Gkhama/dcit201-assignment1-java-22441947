// my name: Georgeo Khama
// student id: 22441947
// question 3 - polymorphism
public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() { return salesTotal; }
    public double getCommissionRate() { return commissionRate; }

    @Override
    public double calculatePay() {
        double base = super.calculatePay();   // the base salary from Employee
        double commission = salesTotal * commissionRate;
        return base + commission;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}