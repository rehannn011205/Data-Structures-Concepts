public class Simple_Factory_Design {
    static void main() {
        BurgerFactory factory = new BurgerFactory();
        Burger burger = factory.getBurger("veg");
        burger.ingredients();
    }
}

interface Burger{
    void ingredients();
}

class VegBurger implements Burger{
    public void ingredients(){
        System.out.println("bread , tomato , potato and sauce");
    }
}
class CheeseBurger implements Burger{
    public void ingredients(){
        System.out.println("bread , tomato , potato , cheese and sauce");
    }
}
class ChickenBurger implements Burger{
    public void ingredients(){
        System.out.println("bread , tomato , potato , sauce , cheese , chicken");
    }
}
class BurgerFactory{
    public Burger getBurger(String burgerName){
        if(burgerName.equals("veg")){
            return new VegBurger();
        }
        else if(burgerName.equals("cheese")){
            return new CheeseBurger();
        }
        else if(burgerName.equals("chicken")){
            return new ChickenBurger();
        }
        else{
            System.out.println("Invalid Order !!!!!");
            throw new RuntimeException("Whats wrong with you !!!!!");
        }
    }
}
