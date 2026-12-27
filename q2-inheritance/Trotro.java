// my name: Georgeo Khama
// student id: 22441947
// question 2 - ineritance
public class Trotro extends Vehicle {
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);  // must call super first
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    @Override
    public double calculateFare(double km) {
        // trotro is cheaper per km: 0.80 instead of 1.50
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        String parent = super.getDetails();
        return parent + " | Route: " + route;
    }
}