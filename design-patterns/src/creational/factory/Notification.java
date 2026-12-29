package creational.factory;

public interface Notification {
    void send(String message);
    default String notifyConfigure(String message){
        return "Notification " + message + " is send via ";
    }
}
