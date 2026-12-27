// my name: Georgeo Khama
// student id: 22441947
// question 4 - abstraction
public class NotificationTest {
    public static void main(String[] args) {
        System.out.println("===== Q4 notification test =====");

        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lecture starts at 10am today in NB."));
        service.add(new EmailNotification("ama@ug.edu.gh", "Your results are out, check Sakai please."));
        service.add(new PushNotification("tok_abcdef123456", "Faculty announcement!"));
        service.add(new SmsNotification("12345", "this one should fail"));          // invalid recipient
        // long sms (>160 chars)
        String longMsg = "";
        for (int i = 0; i < 12; i++) {
            longMsg = longMsg + "Important notice for all students. ";
        }
        service.add(new SmsNotification("0207654321", longMsg));
        service.add(new PushNotification("short", "this push token is too short"));  // invalid

        System.out.println("-- sendAll --");
        double total = service.sendAll();
        System.out.println("TOTAL COST = GHS " + String.format("%.2f", total));

        System.out.println("-- scheduleAll 2026-09-01 08:00 --");
        service.scheduleAll("2026-09-01 08:00");
    }
}