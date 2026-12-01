package WildCards;

import java.util.ArrayList;
import java.util.List;

public class classWildCard1 {
    public static void main(String[] args) {
        List<Dog> dogs = new ArrayList<>();
        dogs.add( new Dog() );
        dogs.add( new Dog() );

        fun(dogs);

        System.out.println();

        List<Animal> animals = new ArrayList<>();
        animals.add( new Animal() );
        animals.add( new Animal() );

        fun(animals);
    }

    static void fun(List<?> list) {
        for(Object obj : list) {
            System.out.println(obj.getClass().getName());

            // I Cant use  the Method of the Specifics class
        }
    }
}

class Animal {
    void eat() {
        System.out.println("Eating");
    }

    void walk() {
        System.out.println("Walking");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Barking");
    }
}
