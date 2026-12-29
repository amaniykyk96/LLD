package creational.factory;

public class SMS implements Notification{
    @Override
    public void send(String message) {
        System.out.println(notifyConfigure(message) + "sms");
    }
}
