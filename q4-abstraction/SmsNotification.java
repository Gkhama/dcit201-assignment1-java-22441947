// my name: Georgeo Khama
// student id: 22441947
// question 4 - abstraction
public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "SMS"; }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r.length() != 10) return false;
        if (r.charAt(0) != '0') return false;
        for (int i = 0; i < r.length(); i++) {
            if (Character.isDigit(r.charAt(i)) == false) return false;
        }
        return true;
    }

    @Override
    public double getCost() {
        // 0.05 per 160 chars or part of 160
        int len = getMessage().length();
        int chunks = (len + 159) / 160;   // ceil without Math.ceil
        if (chunks == 0) chunks = 1;
        return chunks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled at " + dateTime;
    }
}