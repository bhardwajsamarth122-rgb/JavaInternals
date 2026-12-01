package JavaGenrics;

public class GenericClass {
    public static void main(String[] args) {

        Pair<Integer, String> s1 = new Pair<>(1, "Samarth Bhardwaj");
        //System.out.println(s1.getFirst() + ". " + s1.getSecond());

        Pair<String, Double> status = new Pair<>("Samarth Bhardwaj", 92.33);
        System.out.println("Name : " + status.getFirst() + "\n" + "Percentage : " + status.getSecond());

    }
}

class Pair<V1, V2> {
    private final V1 first;
    private final V2 second;

    public Pair (V1 first, V2 second) {
        this.first = first;
        this.second = second;
    }

    public V1 getFirst() {
        return first;
    }

    public V2 getSecond() {
        return second;
    }

}
