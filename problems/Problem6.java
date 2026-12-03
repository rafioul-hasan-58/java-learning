package problems;

class Notification {
    String message;

    Notification(String message) {
        this.message = message;
    }

    void send() {
        System.out.println("Generic notification:" + this.message);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": " + this.message;
    }

    @Override
    public boolean equals(Object o) {

        // 1. Check if both references point to the same object
        if (this == o) {
            return true;
        }

        // 2. Check null and class type
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        // 3. Convert Object into Notification
        Notification notification = (Notification) o;

        // 4. Compare messages
        return this.message.equals(notification.message);
    }
}

class EmailNotification extends Notification {
    String emailAddress;

    EmailNotification(String message, String emailAddress) {
        super(message);
        this.emailAddress = emailAddress;
    }

    @Override
    public void send() {
        System.out.println("Email sent to: " + emailAddress);
        System.out.println("EmailNotification: " + this.message);
    }
}

class SmsNotification extends Notification {
    SmsNotification(String message) {
        super(message);
    }

    @Override
    public void send() {
        String text = this.message.length() < 20 ? this.message : this.message.substring(0, 20);
        System.out.println(text);
    }
}

class PushNotification extends Notification {

    String appName;

    PushNotification(String message, String appName) {
        super(message);
        this.appName = appName;
    }

    @Override
    public void send() {
        System.out.println(this.appName + ":" + this.message);
    }
}

public class Problem6 {
    public static void main(String[] args) {

        EmailNotification email1 = new EmailNotification("Hello", "a@gmail.com");

        EmailNotification email2 = new EmailNotification("Hello", "b@gmail.com");

        SmsNotification sms = new SmsNotification("Hello");

        // Test equals()
        System.out.println("equals() on two identical emails -> "
                + email1.equals(email2));

        System.out.println("equals() on an email and an SMS with the same text -> "
                + email1.equals(sms));

        // Test toString()
        System.out.println(email1);
        System.out.println(sms);
    }
}
