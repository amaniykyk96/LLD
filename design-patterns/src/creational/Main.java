package creational;

import creational.factory.Notification;
import creational.factory.NotificationFactory;
import creational.singleton.BillPughSingleton;
import creational.singleton.EagerSingleton;

public class Main {
    void main(String[] args){
        EagerSingleton e1 = EagerSingleton.getInstance();
        EagerSingleton e2 = EagerSingleton.getInstance();
        System.out.println(e1);
        System.out.println(e2);

        BillPughSingleton e3 = BillPughSingleton.getInstance();
        BillPughSingleton e4 = BillPughSingleton.getInstance();
        System.out.println(e3 == e4);

        // I am not worried about how the each concrete implementation looks like

        // For the future, i am just adding the new concrete implementation for teh interface contractual behaviour
        // and edit the factory.

        // The client code is independent and loosely coupled with which object we need

        // You can see that i do not even need to know the exact name of the class. What i need to know
        // is the type identifier
        // OCP followed, SRP followed
        NotificationFactory notificationFactory = new NotificationFactory();
        Notification smsSender = notificationFactory.getNotifyer("sms");
        smsSender.send("doomsday");
        Notification emailSender = notificationFactory.getNotifyer("email");
        emailSender.send("dune is here");
    }
}