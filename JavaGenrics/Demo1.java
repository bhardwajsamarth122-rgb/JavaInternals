package JavaGenrics;

import java.util.ArrayList;
import java.util.List;

public class Demo1 {
    public static void main(String[] args) {
        Object s = "Hello";
        String s1 = (String) s;

        System.out.println(s1);

        int a = 12;
        Object obj = a;

        System.out.println(obj);

        // Throw An ClassCastException

//        Object obj1 = 12;
//        String s2 = (String) obj1;
//        System.out.println(s2);

        List<Integer> lst = new ArrayList<>();
    }
}
