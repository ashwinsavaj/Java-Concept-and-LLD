package ashwin.lld.design_patterns.creational.factory;


interface Notification {
    void sendMessage(String message);
}

// Concrete Products
class EmailNotification implements Notification {

    public void sendMessage(String message) {
        System.out.println("Sending Email: " + message);
    }
}

class SMSNotification implements Notification {

    public void sendMessage(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

class WhatsAppNotification implements Notification {

    public void sendMessage(String message) {
        System.out.println("Sending WhatsApp: " + message);
    }
}

// Creator
abstract class NotificationFactory {

    public abstract Notification createNotification();
}

// Concrete Creators
class EmailFactory extends NotificationFactory {

    public Notification createNotification() {
        return new EmailNotification();
    }
}

class SMSFactory extends NotificationFactory {

    public Notification createNotification() {
        return new SMSNotification();
    }
}

class WhatsAppFactory extends NotificationFactory {

    public Notification createNotification() {
        return new WhatsAppNotification();
    }
}

// Client
public class FactoryMethodDemo {

    public static void main(String[] args) {

        NotificationFactory factory = new EmailFactory();

        Notification notification = factory.createNotification();

        notification.sendMessage("Your order has been shipped!");

        factory = new SMSFactory();
        notification = factory.createNotification();
        notification.sendMessage("Your OTP is 123456");
    }
}

