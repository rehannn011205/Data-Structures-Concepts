import java.util.Scanner;

public class Factory_Method_Pattern {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Do you want maida/wheat pizza ?");
        String choice = sc.next();
        PizzaFactory pizzaFactory = null;
        if(choice.equals("maida")){
            pizzaFactory = new FastFoodPizzaFactory();
            Pizza p1 = pizzaFactory.getPizza("grilled");
            p1.ingredients();
        }
        else if(choice.equals("wheat")){
            pizzaFactory = new HealthyPizzaFactory();
            Pizza p2 = pizzaFactory.getPizza("chicken");
            p2.ingredients();
        }
        else{
            throw new RuntimeException("invalid input !!!");
        }
    }
}

interface Pizza{
    void ingredients();
}
class GrilledPizza implements Pizza{
    public void ingredients(){
        System.out.println("base(maida) , veggies , meyo");
    }
}
class CornPizza implements Pizza{
    public void ingredients(){
        System.out.println("base(maida) , veggies , meyo , corn");
    }
}
class GrilledWheatPizza implements Pizza{
    public void ingredients(){
        System.out.println("base(wheat) , veggies , meyo");
    }
}
class CornWheatPizza implements Pizza{
    public void ingredients(){
        System.out.println("base(wheat) , veggies , meyo , corn");
    }
}
class ChickenPizza implements Pizza{
    public void ingredients(){
        System.out.println("base(maida) , veggies , meyo , chicken , cheese");
    }
}
class ChickenWheatPizza implements Pizza{
    public void ingredients(){
        System.out.println("base(wheat) , veggies , meyo , corn , chicken , cheese");
    }
}

interface PizzaFactory{
    Pizza getPizza(String pizzaName);
}
class FastFoodPizzaFactory implements PizzaFactory{
    public Pizza getPizza(String pizza){
        if(pizza.equals("grilled")){
            return new GrilledPizza();
        }
        else if(pizza.equals("corn")){
            return new CornPizza();
        }
        else if(pizza.equals("chicken")){
            return new ChickenPizza();
        }
        else{
            throw new RuntimeException("Whats wrong with you enter correct pizza type !!");
        }
    }
}

class HealthyPizzaFactory implements PizzaFactory{
    public Pizza getPizza(String pizza){
        if(pizza.equals("grilled")){
            return new GrilledWheatPizza();
        }
        else if(pizza.equals("corn")){
            return new CornWheatPizza();
        }
        else if(pizza.equals("chicken")){
            return new GrilledWheatPizza();
        }
        else{
            throw new RuntimeException("Whats wrong with you enter correct pizza type !!");
        }
    }
}
