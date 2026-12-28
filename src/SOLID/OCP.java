package SOLID;
interface  Payment{
    void pay(int amount);
}

class UPIPayment implements Payment{

    @Override
    public void pay(int amuount) {
        System.out.println("Payment Done using UPI");
    }

}
class CardPayment implements Payment{

    @Override
    public void pay(int amount) {
        System.out.println("Payment Done using Card");
    }
}
public class OCP {
    public void pay(Payment method,int amount){
        method.pay(amount);
    }
}
