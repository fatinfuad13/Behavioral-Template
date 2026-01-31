// Abstract Class (Template)
abstract class NotificationTemplate {

    // Template Method (fixed structure)
    public final void send(String message) {
        prepareMessage(message);
        formatMessage(message);
        sendMessage(message);   // This varies
        logNotification();
    }

    // Common steps (same for all)
    protected void prepareMessage(String message) {
        System.out.println("Preparing notification content...");
    }

    protected void formatMessage(String message) {
        System.out.println("Formatting message: " + message);
    }

    // Step that subclasses must implement
    protected abstract void sendMessage(String message);

    protected void logNotification() {
        System.out.println("Notification sent successfully.\n");
    }
}

// Concrete Class 1: Email
class EmailNotification extends NotificationTemplate {

    protected void sendMessage(String message) {
        System.out.println("Sending EMAIL: " + message);
    }
}

// Concrete Class 2: SMS
class SMSNotification extends NotificationTemplate {

    protected void sendMessage(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

// Concrete Class 3: Mobile App
class AppNotification extends NotificationTemplate {

    protected void sendMessage(String message) {
        System.out.println("Sending APP Notification: " + message);
    }
}

// Client
public class BankingNotificationTemplateDemo {

    public static void main(String[] args) {

        NotificationTemplate email = new EmailNotification();
        NotificationTemplate sms = new SMSNotification();
        NotificationTemplate app = new AppNotification();

        email.send("Transaction of $500 completed.");
        sms.send("Low balance warning!");
        app.send("New promotional offer available!");
    }
}
