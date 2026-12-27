// my name: Georgeo Khama
// student id: 22441947
// question 4 - abstraction
public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Email"; }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        int at = r.indexOf('@');
        if (at <= 0) return false;                 // @ must exist and not be first
        int dot = r.indexOf('.', at);
        if (dot <= at + 1) return false;            // dot must be after @ and not right after
        return true;
    }

    @Override
    public double getCost() { return 0; }   // email is free

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled at " + dateTime;
    }
}