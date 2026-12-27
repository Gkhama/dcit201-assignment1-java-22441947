// my name: Georgeo Khama
// student id: 22441947
// question 4 - abstraction
public class PushNotification extends Notification {
    // note: NOT Schedulable

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Push"; }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r.startsWith("tok_") == false) return false;
        if (r.length() < 12) return false;
        return true;
    }

    @Override
    public double getCost() { return 0; }   // push is free
}