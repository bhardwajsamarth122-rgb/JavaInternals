package PillarOFOOP.Abstraction.AbstractionInterfaceUsage;

public class Main {
    public static void main(String[] args) {
        Car c = new EV();
        c.SetName("Tata EV");
        c.start();
        c.accelerate();
        c.breaking();
    }
}
