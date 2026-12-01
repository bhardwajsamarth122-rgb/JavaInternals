package strings;

public class demo1 {
    public static void main(String[] args) {
        String s1 = new String(""); // inside Normal Heap During Runtime
        String s2 = ""; // Stored in String pool

        String s3  = "Samarth"; // String pool
        String s4 = new String(s3); // Normal Heap

        String s = "Hello_world";

        String s_ = new String(s.toCharArray(), 0, 5);
        System.out.println(s_);

        byte[] arr = {97, 98, 99};
        String s5 = new String(arr, 0, 3);
        System.out.println(s5);
    }
}
