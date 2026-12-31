package Data_Structures_Concepts;

public class Singleton_Pattern {
    static void main() {
        Factory fac1 = Factory.getFactory();
        Factory fac2 = Factory.getFactory();
    }
}

class Factory{
    static Factory factory = null;
    private Factory(){
        System.out.println("hiiii I am created !");
    }

    public static Factory getFactory(){
        if(factory == null){ // to prevent waiting of calls when factory is initialized
            synchronized(Factory.class){
                if(factory == null) { // if 2 or more calls enter for preventing multiple initialization
                    factory = new Factory();
                    return factory;
                }
            }
        }
        return factory;
    }
}
