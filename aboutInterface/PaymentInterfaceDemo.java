package aboutInterface;

public class PaymentInterfaceDemo {
    public static void main(String[] args) {
        Payment p = new CreditCard();
        p.pay();
    }
}

interface Payment {
    void pay();
}

class CreditCard implements Payment {
    @Override
    public void pay () {
        System.out.println("Paying Via CreditCard");
    }
}