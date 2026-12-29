package creational.factory;

public class Email implements Notification{
    @Override
    public void send(String message) {
        System.out.println(notifyConfigure(message) + "email");
    }
}
