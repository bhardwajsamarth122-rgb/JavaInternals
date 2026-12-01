package PillarOFOOP.Inhertence.simpleExample;

public class Vehical {
    String name;

    public void start() {
        System.out.println(name + " is Started");
    }

    public void run() {
        System.out.println(name + " Started Running !");
        try{
            Thread.sleep(1000);
        } catch (Exception ignored){}
    }
    public void stop() {
        System.out.println(name + " Stopped");
    }
}
