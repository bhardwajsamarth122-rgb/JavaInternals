package PillarOFOOP.Inhertence.multiInheritance;

public class MultipleInheritance {

    public static void main(String[] args) {
        smartPhone sm1 = new smartPhone();
        sm1.click();
        sm1.playMusic();
        sm1.video();
    }

}

interface Music {
    default void playMusic() {
        System.out.println("Music Started Playing");
    }
}

interface Camera {
    default void click() {
        System.out.println("!!! Click !!!");
    }

    default void video() {
        System.out.println("Starting Recording Video");
    }
}

class smartPhone implements Music, Camera {
    @Override
    public void click() {
        Camera.super.click();
    }

    @Override
    public void playMusic() {
        Music.super.playMusic();
    }

    @Override
    public void video() {
        Camera.super.video();
    }
}
