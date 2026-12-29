package creational.factory;

public class NotificationFactory {
    public Notification getNotifyer(String type){
        if(type.equalsIgnoreCase("sms")){
            return new SMS();
        }else if(type.equalsIgnoreCase("email")){
            return new Email();
        }
        return null;
    }
}
