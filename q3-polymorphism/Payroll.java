// my name: Georgeo Khama
// student id: 22441947
// question 3 - polymorphism
public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }
        return total;
    }

    // overloaded bonus methods
    public static double calculateBonus(Employee e) {
        double pay = e.calculatePay();
        return pay * 10 / 100;  // 10%
    }

    public static double calculateBonus(Employee e, double percent) {
        double pay = e.calculatePay();
        return pay * percent / 100;
    }

    public static String describe(Employee e) {
        // pattern matching instanceof
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount of GHS " + String.format("%.2f", e.calculatePay());
        }
    }
}