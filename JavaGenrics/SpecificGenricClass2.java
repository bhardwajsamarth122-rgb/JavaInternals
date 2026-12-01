package JavaGenrics;

public class SpecificGenricClass2 {
    public static void main(String[] args) {
        // Can Not use Dog in this :
//        Box1<Dog> b = new Box1<>();

        Fish f1 = new Fish();

        Box1<Fish> b1 = new Box1<>(f1);
        b1.swim();

        Swimable s = new Fish();
        s.swim();
    }
}


class Box1<V extends Animal & Swimable> {
    V fish1;

    public Box1(V f) {
        fish1 = f;
    }

    public void swim() {
        fish1.swim();
    }
}

class Animal {
    void displayStatus() {
        System.out.println("Hi I Am An Animal !");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("I am Barking");
    }
}

interface Swimable {
    void swim();
}

class Fish extends Animal implements Swimable {
    @Override
    public void swim() {
        System.out.println("I Can Swim");
    }
}
