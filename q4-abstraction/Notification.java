// my name: Georgeo Khama
// student id: 22441947
// question 4 - abstraction
public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    // final so subclasses can't mess it up
    public final String send() {
        if (isValidRecipient() == false) {
            return "FAILED to send " + getChannel() + " to " + recipient + " (invalid recipient)";
        }
        // only show first 30 chars
        String preview;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        } else {
            preview = message;
        }
        return getChannel() + " -> " + recipient + " : \"" + preview + "\" (cost GHS "
             + String.format("%.2f", getCost()) + ")";
    }
}