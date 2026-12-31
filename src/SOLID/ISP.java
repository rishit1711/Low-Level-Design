package SOLID;
interface chefActions{
    void cook();
    void decideManu();
}
interface waiterActions{
    void takeFood();
    void serveFood();
}
interface  helperActions{
    void washPlate();
}
class Waiter implements waiterActions{

    @Override
    public void takeFood() {
        System.out.println("Bringing Food");
    }

    @Override
    public void serveFood() {
        System.out.println("Serving Food");
    }
}
class Chef implements   chefActions{

    @Override
    public void cook() {
        System.out.println("Cooking Food");
    }

    @Override
    public void decideManu() {
        System.out.println("Deciding Menu");
    }

}
class Helper implements helperActions{

    @Override
    public void washPlate() {
        System.out.println("Washing Plates");
    }
}
// har banda apna kam kr rha hai aur whi interface implement kr rha hai jo uska kam haik
public class ISP {

}
