package CollectionFrameWork.collectionInterface;

import java.util.*;

public class CollectionInterfaceDemo {
    public static void main(String[] args) {
        Collection<Integer>  c = new HashSet<>();

        c.add(1);
        c.add(2);
        c.add(3);

        System.out.println("size : " +  c.size());

        System.out.println("isEmpty : " + c.isEmpty());

        System.out.println("If 2 exists : " + c.contains(2));

        Object[] obj =  c.toArray();
        // Or
        Integer[] arr = c.toArray(new Integer[0]);
        for(int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
        System.out.println(c.add(3)); // false
        System.out.println(c.add(4)); // true

        System.out.println(c.remove(4));
        System.out.println(c.remove(4));

        c.addAll(List.of(4,5,6));
        c.addAll(Set.of(7,8,9));

        System.out.println(c);
        System.out.println(c.containsAll(List.of(2,3,4,9,9)));  // true
        System.out.println(c.containsAll(List.of(2,3,4,9, 10))); // false

        c.removeAll(List.of(1, 2, 3, 4, 8));
        System.out.println(c);

        c.clear();
        System.out.println(c);

    }
}
