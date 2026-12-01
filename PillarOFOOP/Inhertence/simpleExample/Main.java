package PillarOFOOP.Inhertence.simpleExample;

public class Main{
    public static void main(String[] args) {
        Car car = new Car();
        car.name = "Porch";
        car.model = "rrtXSport1190";
        System.out.println(
                "Currently I am riding the car : " +
                        car.name +
                        " || Model : " +
                        car.model);
        try{
            Thread.sleep(4000);
        } catch (Exception ignored){}


        car.start();
        try{
            Thread.sleep(1000);
        } catch (Exception ignored){}

        car.honk();
        try{
            Thread.sleep(5000);
        } catch (Exception ignored){}

        car.sportMode();
        try{
            Thread.sleep(9000);
        } catch (Exception ignored){}

        car.TurnOffSportMode();
        try{
            Thread.sleep(900);
        } catch (Exception ignored){}

        car.honk();
        try{
            Thread.sleep(2000);
        } catch (Exception ignored){}

        car.stop();
    }
}

class Car extends Vehical {
    String model;
    int gear;

    public void honk() {
        System.out.println("! HONK !");
    }

    public void sportMode() {
        System.out.println("Sport Mode Activated");
    }

    public void TurnOffSportMode() {
        System.out.println("Sport Mode Terminated");
    }

    public void GearUp() {
        if(gear + 1 > 5) {
            System.out.println("Max Gear Limit Reached");
            return;
        }
        gear += 1;
        System.out.println("GearUp to gear : " + gear);
    }

    public void GearDown() {
        if(gear - 1 == 0) {
            System.out.println("Already on the minimum Gear");
            return;
        }
        gear -= 1;
        System.out.println("GearDown to gear : " + gear);
    }

}
