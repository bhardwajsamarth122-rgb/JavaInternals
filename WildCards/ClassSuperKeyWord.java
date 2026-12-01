package WildCards;

import java.util.ArrayList;
import java.util.List;

public class ClassSuperKeyWord {
    public static void main(String[] args) {

        System.out.println();

        List<Animal> animals = new ArrayList<>();
        animals.add( new Animal() );
        animals.add( new Animal() );

        fun(animals);
    }
    // Super allow Object and Animal type list

    // But now i can't read the methods, i only read object class method
    static void fun(List<? super Animal> list) {
       list.add(new Animal()); // Allowed

//        list.get(0).eat(); // not Allowed
        System.out.println(list.get(0).getClass().getName());

    }
}
