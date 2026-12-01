package JavaGenrics;

public class GenericMethod {
    public static void main(String[] args) {

        System.out.println(getNum("Hello Bro"));
        printEm("Name", "Samarth Bhardwaj");

    }
    public static <V> V getNum(V first) {
        return first;
    }

    public static <V1, V2> void printEm(V1 first, V2 second) {
        System.out.println(first + " -> " + second);
    }
}
