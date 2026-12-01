package PillarOFOOP.Abstraction.AbstractionAbstractClass;

public class AbstractionMain {
    public static void main(String[] args) {
        Car c1 = new FuelClass();
        c1.name = "Honda Diesel Car";
        c1.start();
        c1.accelerate();
        c1.Break();

        System.out.println();

        Car c2 = new ElectricClass();
        c2.name = "Tata EV";
        c2.start();
        c2.accelerate();
        c2.Break();
    }
}

