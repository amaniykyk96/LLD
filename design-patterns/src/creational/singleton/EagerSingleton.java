package creational.singleton;

// Thread safe
// Object is created at the time of class loading
public class EagerSingleton {
    private static final EagerSingleton eagerSingleton = new EagerSingleton();
    private EagerSingleton(){
    }
    public static EagerSingleton getInstance(){
        return eagerSingleton;
    }
}
