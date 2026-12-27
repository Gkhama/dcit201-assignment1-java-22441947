// my name: Georgeo Khama
// student id: 22441947
// question 2 - ineritance
public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String reg, int capacity, double baseFare, String company) {
        super(reg, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
    // no calculateFare override - uses Vehicle's one
}