// my name: Georgeo Khama
// student id: 22441947
// question 4 - abstraction
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> list = new ArrayList<Notification>();

    public void add(Notification n) {
        list.add(n);
    }

    public double sendAll() {
        double total = 0;
        for (int i = 0; i < list.size(); i++) {
            Notification n = list.get(i);
            String result = n.send();
            System.out.println(result);
            if (n.isValidRecipient()) {
                total = total + n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (int i = 0; i < list.size(); i++) {
            Notification n = list.get(i);
            if (n.isValidRecipient() && n instanceof Schedulable) {
                Schedulable s = (Schedulable) n;
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}