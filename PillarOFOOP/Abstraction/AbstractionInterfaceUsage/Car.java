package PillarOFOOP.Abstraction.AbstractionInterfaceUsage;

public interface Car {
    void start();
    void accelerate();
    void breaking();

    void SetName(String name);
}

class EV implements Car {

    String name;

    @Override
    public void SetName(String name) {
        this.name = name;
    }

    @Override
    public void start() {
        System.out.println("Starting " + name + " (EV Car)");
    }

    @Override
    public void accelerate() {
        System.out.println("Accelerating " + name + " (EV Car)");
    }

    @Override
    public void breaking() {
        System.out.println("Applying the Breaks on " + name + " (EV Car)");
    }
}

class FuleCar implements Car {

    String name;

    @Override
    public void SetName(String name) {
        this.name = name;
    }

    @Override
    public void start() {
        System.out.println("Starting " + name + " (Fuel Car)");
    }

    @Override
    public void accelerate() {
        System.out.println("Accelerating " + name + " (Fuel Car)");
    }

    @Override
    public void breaking() {
        System.out.println("Applying the Breaks on " + name + " (Fuel Car)");
    }
}
