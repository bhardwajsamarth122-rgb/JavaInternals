package JavaGenrics;

public class inVarianceInGenerics {
    public static void main(String[] args) {

        Animals[] array = new Dogy[10];

        for(int i = 0; i < 10; i++) {
            array[i] = new Dogy();
        }
        array[0] = new Animals();

        for(Animals d : array) {
            d.eat();
        }


    }
}

class Animals {
    void eat() {
        System.out.println("Eating");
    }

    void walk() {
        System.out.println("Walking");
    }
}

class Dogy extends Animals {
    void bark() {
        System.out.println("Barking");
    }
}
