// my name: Georgeo Khama
// student id: 22441947
// question 2 - ineritance
public class VehicleTest {
    public static void main(String[] args) {
        System.out.println("===== Q2 vehicle test =====");

        Vehicle[] fleet = new Vehicle[4];
        fleet[0] = new Trotro("GR-1234-24", 15, 10.0, "Circle-Madina");
        fleet[1] = new Taxi("GT-5678-24", 20.0, true);
        fleet[2] = new IntercityBus("GR-9999-24", 45, 50.0, "MMTC");
        fleet[3] = new VipBus("GT-1111-24", 30, 80.0, "VIP Transport", true);

        double km = 20;
        for (int i = 0; i < fleet.length; i++) {
            Vehicle v = fleet[i];
            System.out.println(v.getDetails());
            double fare = v.calculateFare(km);
            System.out.println("   fare for " + km + " km = GHS " + String.format("%.2f", fare));
            System.out.println();
        }
    }
}