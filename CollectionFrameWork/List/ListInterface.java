package CollectionFrameWork.List;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListInterface {
    public static void main(String[] args) {
        List<Integer> lst = new ArrayList<>();
        lst.add(1);
        lst.add(2);
        lst.add(3);

        System.out.println(lst.get(1)); // 2
        lst.set(1, 5);
        System.out.println(lst); // 1,5,3

        lst.addAll(0, List.of(4,5,6));
        System.out.println(lst);

        lst.remove(0);
        System.out.println(lst);
        System.out.println(lst.indexOf(5));

        ListIterator<Integer> it = lst.listIterator();
        while(it.hasNext()) {
            System.out.print(it.next());
            if(it.hasNext()) {
                System.out.print(", ");
            }
        }
        System.out.println();

        while(it.hasPrevious()) {
            System.out.print(it.previous());
            if(it.hasPrevious()) {
                System.out.print(", ");
            }
        }
        System.out.println();

        lst.clear();
        System.out.println(lst);
        lst.add(7);
        lst.addAll(0, List.of(1,2,3,4,5,6));

       List<Integer> lst2 = List.copyOf(lst);
        System.out.println(lst2);

    }
}
