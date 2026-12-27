// my name: Georgeo Khama
// student id: 22441947
// question 3 - polymorphism
public class PayrollTest {
    public static void main(String[] args) {
        System.out.println("===== Q3 payroll test =====");

        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Ama Serwaa", "EMP001", 5000);
        staff[1] = new HourlyEmployee("Kwame Mensah", "EMP002", 20, 180); // 20/hr, 180 hrs
        staff[2] = new CommissionEmployee("Efua Owusu", "EMP003", 3000, 20000, 0.05);
        staff[3] = new Intern("Kofi Annan", "EMP004");

        System.out.println("-- everyone --");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);   // toString calls the overridden methods
        }

        double total = Payroll.totalPayroll(staff);
        System.out.println("total payroll = GHS " + String.format("%.2f", total));

        System.out.println("-- bonuses for Kwame --");
        System.out.println("10% bonus = GHS " + String.format("%.2f", Payroll.calculateBonus(staff[1])));
        System.out.println("25% bonus = GHS " + String.format("%.2f", Payroll.calculateBonus(staff[1], 25)));

        System.out.println("-- describe everyone --");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}