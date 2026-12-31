package Data_Structures_Concepts;

public class Strategy_Design_Pattern {
    static void main() {
         Robot robo = new Robot(new Can_Walkable(),new Non_Talkable(),new Moderate_Speed(),new Can_Flyable());
         robo.getMovement().method();
         robo.getTalkable().method();
    }
}

interface Walkable{
    void method();
}
class Non_Walkable implements Walkable{
    public void method(){
        System.out.println("I cant walk");
    }
}
class Can_Walkable implements Walkable{
    public void method(){
        System.out.println("I can walk");
    }
}

interface Talkable{
    void method();
}
class Non_Talkable implements Talkable{
    public void method(){
        System.out.println("I cant talk");
    }
}
class Can_Talkable implements Talkable{
    public void method(){
        System.out.println("I can talk");
    }
}

interface Flyable{
    void method();
}
class Non_Flyable implements Flyable{
    public void method(){
        System.out.println("I cant Fly");
    }
}
class Can_Flyable implements Flyable{
    public void method(){
        System.out.println("I can Fly");
    }
}

interface Movement{
    void method();
}
class Fast implements Movement{
    public void method(){
        System.out.println("I move fast");
    }
}
class Slow implements Movement{
    public void method(){
        System.out.println("I move slowly");
    }
}
class Moderate_Speed implements Movement{
    public void method(){
        System.out.println("I move in moderate speed");
    }
}

class Robot{
    private Walkable walkable;
    private Talkable talkable;
    private Movement movement;
    private Flyable flyable;

    public Robot(Walkable walkable, Talkable talkable, Movement movement, Flyable flyable) {
        this.walkable = walkable;
        this.talkable = talkable;
        this.movement = movement;
        this.flyable = flyable;
    }

    public Walkable getWalkable() {
        return walkable;
    }

    public void setWalkable(Walkable walkable) {
        this.walkable = walkable;
    }

    public Talkable getTalkable() {
        return talkable;
    }

    public void setTalkable(Talkable talkable) {
        this.talkable = talkable;
    }

    public Movement getMovement() {
        return movement;
    }

    public void setMovement(Movement movement) {
        this.movement = movement;
    }

    public Flyable getFlyable() {
        return flyable;
    }

    public void setFlyable(Flyable flyable) {
        this.flyable = flyable;
    }
}


