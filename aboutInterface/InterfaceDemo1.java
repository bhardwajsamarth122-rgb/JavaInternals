package aboutInterface;

public class InterfaceDemo1 {
    public static void main(String[] args) {

//      This style will let you Access more classes which will
//      going to implement Car interface
        Car c = new BlackThar();
        c.drive();

        // Abstract class can declare the object of All the child classes !
        Thar t = new BlackThar();
        t.drive();

        // This will only let you access Thar Class !
        BlackThar b = new BlackThar();
        b.drive();

    }
}

interface Car {
    public void drive();
}

abstract class Thar implements Car {
    abstract public void drive();
}

class BlackThar extends Thar {
    @Override
    public void drive() {
        System.out.println("I Am Riding Black Thar !");
    }
}
