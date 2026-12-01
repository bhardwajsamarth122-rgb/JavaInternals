package WildCards;

import java.util.ArrayList;
import java.util.List;

public class ClassWildCard2 {

    public static void main(String[] args) {

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog());
        dogs.add(new Dog());

        fun(dogs);

        System.out.println();

        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal());
        animals.add(new Animal());

        fun(animals);

    }

    static void fun(List<? extends Animal> list) {
        for(Animal a : list) {
            a.eat();

            // Here I can only read the methods but still cant write or add anything in the list
            // Hence I need to Use the Super keyword for writing in the list !
        }
    }
}
