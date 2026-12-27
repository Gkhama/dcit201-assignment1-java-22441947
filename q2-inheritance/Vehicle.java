// my name: Georgeo Khama
// student id: 22441947
// question 2 - ineritance
public class Vehicle {
    public static final double RATE_PER_KM = 1.50;

    private final String registrationNumber;  // final, no setter
    private final int capacity;
    protected double baseFare;   // protected so children can use it

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // final so subclasses can't override it
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        double fare = baseFare + RATE_PER_KM * km;
        return fare;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}