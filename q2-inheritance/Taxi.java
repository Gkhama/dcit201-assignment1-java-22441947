// my name: Georgeo Khama
// student id: 22441947
// question 2 - ineritance
public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);   // taxis always have capacity 4
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double normal = super.calculateFare(km);
        if (airConditioned == true) {
            normal = normal * 1.20;   // 20% more for AC
        }
        return normal;
    }

    @Override
    public String getDetails() {
        String s = super.getDetails();
        if (airConditioned) {
            s = s + " | A/C: Yes";
        } else {
            s = s + " | A/C: No";
        }
        return s;
    }
}