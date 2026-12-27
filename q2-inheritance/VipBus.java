// my name: Georgeo Khama
// student id: 22441947
// question 2 - ineritance
public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare, String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        // 1.5 times the intercity bus fare
        double busFare = super.calculateFare(km);
        return busFare * 1.5;
    }

    @Override
    public String getDetails() {
        String s = super.getDetails();
        if (hasWifi) {
            s = s + " | Wi-Fi: Yes";
        } else {
            s = s + " | Wi-Fi: No";
        }
        return s;
    }
}