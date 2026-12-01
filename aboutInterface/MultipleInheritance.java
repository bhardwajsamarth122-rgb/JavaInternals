package aboutInterface;

public class MultipleInheritance {
    public static void main(String[] args) {
        StreetDog d = new StreetDog();
        d.eat();
        d.bark();
    }
}

interface Eat {
    void eat();

    // can be used only by the Interface Name
    static void notEating() {
        System.out.println("notEating");
    }
}

interface Bark {
    default void notBarking() {
        System.out.println("not barking");
    }
    void bark();
}

class StreetDog implements Eat, Bark{

    @Override
    public void eat() {
        System.out.println("Dog is Eating");
    }

    @Override
    public void bark() {
        System.out.println("Dog is Barking");
    }


}
