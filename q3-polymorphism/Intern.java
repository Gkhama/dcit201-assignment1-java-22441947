// my name: Georgeo Khama
// student id: 22441947
// question 3 - polymorphism
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);   // fixed stipend 1200
    }

    @Override
    public String getRole() {
        return "Intern";
    }
    // pay is just the stipend from Employee, so no calculatePay override needed
}