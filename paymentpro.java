interface Payment {
    void pay();
    
}
class Gpay implements Payment {
    @Override
    public void pay() {
        System.out.println("Payment done through Gpay");
    }
}
class Phonepe implements Payment {
    @Override
    public void pay() {
        System.out.println("Payment done through Phonepe");
    }
}
public class paymentpro {
    public static void main(String[] args) {
        Payment p = new Gpay();
        p.pay();
        p = new Phonepe();
        p.pay();
    }
}
