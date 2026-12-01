package PillarOFOOP.Polymorphism.Overriding;

public class OverRidingMain {
    public static void main(String[] args) {
        Animals a = new Duck();
        a.run();
        Animals b = new Dog();
        b.run();
    }
}

class Animals {
    public void run() {}
}

class Duck extends Animals {
    @Override
    public void run() {
        System.out.println("Quack !! Quack !! << Duck is Running >> ");
    }
}

class Dog extends Animals {
    @Override
    public void run() {
        System.out.println("Bhau !! Bhaw !! << Dog is Running >> ");
    }
}


