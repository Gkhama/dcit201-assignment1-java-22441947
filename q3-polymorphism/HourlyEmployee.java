// my name: Georgeo Khama
// student id: 22441947
// question 3 - polymorphism
public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);   // no fixed monthly salary
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() { return hourlyRate; }
    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        double pay;
        if (hoursWorked <= 160) {
            pay = hourlyRate * hoursWorked;
        } else {
            double normalHours = 160;
            double overtimeHours = hoursWorked - 160;
            pay = hourlyRate * normalHours + overtimeHours * hourlyRate * 1.5;
        }
        return pay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}