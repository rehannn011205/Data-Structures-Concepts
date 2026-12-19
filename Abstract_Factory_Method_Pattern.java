public class Abstract_Factory_Method_Pattern {
    static void main() {
        BreakfastFactory factory = new HealthyRollAndShawarmaFactory();
        Shawarma shawarma = factory.getShawarma("chicken");
        shawarma.getIngredients();
    }
}

interface Roll{
    void getIngredients();
}
class VeggieRoll implements Roll{
    public void getIngredients(){
        System.out.println("roti(maida) , veggies , sauce");
    }
}
class PaneerRoll implements Roll{
    public void getIngredients(){
        System.out.println("roti(maida) , veggies , paneer , sauce");
    }
}
class ChickenRoll implements Roll{
    public void getIngredients(){
        System.out.println("roti(maida) , chcicken , sauce , cheese");
    }
}
class VeggieWheatRoll implements Roll{
    public void getIngredients(){
        System.out.println("chapati , veggies , sauce");
    }
}
class PaneerWheatRoll implements Roll{
    public void getIngredients(){
        System.out.println("chapati , veggies , paneer , sauce");
    }
}
class ChickeWheatnRoll implements Roll{
    public void getIngredients(){
        System.out.println("chapati , chcicken , sauce , cheese");
    }
}

interface Shawarma{
    void getIngredients();
}
class VeggieShawarma implements Shawarma{
    public void getIngredients(){
        System.out.println("roti(maida) , veggies , sauce");
    }
}
class PaneerShawarma implements Shawarma{
    public void getIngredients(){
        System.out.println("roti(maida) , veggies , paneer , sauce");
    }
}
class ChickenShawarma implements Shawarma{
    public void getIngredients(){
        System.out.println("roti(maida) , chcicken , sauce , cheese");
    }
}
class VeggieWheatShawarma implements Shawarma{
    public void getIngredients(){
        System.out.println("chapati , veggies , sauce");
    }
}
class PaneerWheatShawarma implements Shawarma{
    public void getIngredients(){
        System.out.println("chapati , veggies , paneer , sauce");
    }
}
class ChickenWheatShawarma implements Shawarma{
    public void getIngredients(){
        System.out.println("chapati , chcicken , sauce , cheese");
    }
}

interface BreakfastFactory{
    Roll getRoll(String type);
    Shawarma getShawarma(String type);
}
class FastFoodRollAndShawarmaFactory implements BreakfastFactory{
    public Roll getRoll(String type){
        if(type.equals("veggie")){
            return new VeggieRoll();
        }
        else if(type.equals("paneer")){
            return new PaneerRoll();
        }
        else if(type.equals("chicken")){
            return new ChickenRoll();
        }
        else{
            throw new RuntimeException("Idiot ! Enter valid choice !!!");
        }
    }
    public Shawarma getShawarma(String type){
        if(type.equals("veggie")){
            return new VeggieShawarma();
        }
        else if(type.equals("paneer")){
            return new PaneerShawarma();
        }
        else if(type.equals("chicken")){
            return new ChickenShawarma();
        }
        else{
            throw new RuntimeException("Idiot ! Enter valid choice !!!");
        }
    }
}
class HealthyRollAndShawarmaFactory implements BreakfastFactory{
    public Roll getRoll(String type){
        if(type.equals("veggie")){
           return new VeggieWheatRoll();
        }
        else if(type.equals("paneer")){
           return new PaneerWheatRoll();
        }
        else if(type.equals("chicken")){
            return new ChickeWheatnRoll();
        }
        else{
            throw new RuntimeException("Idiot ! Enter valid choice !!!");
        }
    }
    public Shawarma getShawarma(String type){
        if(type.equals("veggie")){
            return new VeggieWheatShawarma();
        }
        else if(type.equals("paneer")){
            return new PaneerWheatShawarma();
        }
        else if(type.equals("chicken")){
            return new ChickenWheatShawarma();
        }
        else{
            throw new RuntimeException("Idiot ! Enter valid choice !!!");
        }
    }
}