package JavaGenrics;

public class ObjectAsGenrics {
    public static void main(String[] args) {

        Box b1 = new Box(12);
        System.out.println(b1.getValue());

        int ans = (int) b1.getValue();
        System.out.println(ans);

        Box b2 = new Box("Samarth Bhardwaj");
        String s = (String) b2.getValue();

        // Problem is Each time i am needing a DownCasting !!

        // So Basically i need Generics For a Generic Class

    }
}

class Box {
    private Object value;

    public Box(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }
}
