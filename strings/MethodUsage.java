package strings;

public class MethodUsage {
    public static void main(String[] args) {
        String s1 = new String("Samarth");
        // After this , 1 "Samarth" is created in the Normal Heap and one is Created in the String Pool

        // Type -> Emptiness
        int len = s1.length();


        String s2 = "    ";
        boolean empty = s2.isEmpty(); // False
        boolean blank = s1.isBlank(); // True

        // Type -> Character Access
        System.out.println(s1.charAt(3));
        char[] arr = s1.toCharArray();

        // Type -> Comparison

        String s3 = "Samarth";
        String s4 = "Samarth";

        System.out.println(s3.equals(s4)); // True
        System.out.println(s1.equals(s3)); // False

        String s5 = "samarth";
        System.out.println(s3.equalsIgnoreCase(s5)); // True

        String s6 = "abc";
        String s7 = "abe";

        System.out.println(s6.compareTo(s7)); // -2 because abc is smaller by 2 unit

        boolean contains = s6.contains("bc");
        System.out.println(contains); // true

        System.out.println(s1.indexOf("rth"));
        System.out.println(s1.indexOf('r'));

        System.out.println(s1.startsWith("Sam"));
        System.out.println(s1.endsWith("rth"));

        System.out.println(s1.substring(0, 3));

        System.out.println(s1.toUpperCase());
        System.out.println(s1.toLowerCase());

        String s9 = "  Aditya   ";
        System.out.println(s9.trim());
        System.out.println(s9.strip());

        System.out.println(s1.repeat(2));

        String s10 = "Samarth_Samarth";

        System.out.println(s10.replace("S", "r"));
        System.out.println(s10.replaceAll("S", "R"));

        String v = "Aditya,Rohit,Rohan";
        String[] arr1 = v.split(",");

        for(String val : arr1) {
            System.out.println(val);
        }

        System.out.println(String.join("+", "a", "b", "c"));
        String v1 = String.valueOf(10);
        System.out.println(v1);

        String v2 = s1.intern();
        System.out.println(v2 == s1); // False
        // v2 -> point to String pool;
        // s1 -> points to the Normal Heap

        int age = 23;
        String v3 = """
                My Name is %s, and My age is %d
                """.formatted(s1, age);

        System.out.println(v3);
    }
}
