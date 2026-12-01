package aboutAbstractClass;

public class abstractClass {
    public static void main(String[] args) {

    }
}

abstract class Animals {
    void WakeUp(){}
    abstract void makeSound();
}

class Dog extends Animals {

    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}
