package PillarOFOOP.Abstraction.AbstractionAbstractClass;

abstract public class Car {
    String name;

    public void start() {
        System.out.println("Starting " + name );
    }

    abstract void accelerate() ;
    abstract void Break();
}

class FuelClass extends Car{

    @Override
    void accelerate() {
        System.out.println("Acceleration of Fuel Car Started");
    }

    @Override
    void Break() {
        System.out.println("Apply Break in Fuel Car");
    }
}

class ElectricClass extends Car {

    @Override
    void accelerate() {
        System.out.println("Acceleration of Electric Car Started");
    }

    @Override
    void Break() {
        System.out.println("Apply Break in Electric Car");
    }
}