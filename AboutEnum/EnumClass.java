package AboutEnum;

public class EnumClass {

    public static void main(String[] args) {

        Direction d = Direction.EAST;
        int degree = d.getDegree();

        System.out.println("Direction : " + d.name());
        System.out.println("Degree : " + degree);
        System.out.print("Movement :"); d.move();
        System.out.println();

        System.out.println("All Direction : ");
        Direction[] direction = Direction.values();
        for(Direction d_ : direction) {
            System.out.println(d_.name());
        }

        Direction d2 = Direction.valueOf("EAST");
        System.out.println(d2.name());

//        Throw an IllegalArgumentException Because there is no Object named -> East.
//        Direction d1 = Direction.valueOf("East");
//        System.out.println(d1.name());


    }
}

enum Direction {
    NORTH(0){
        @Override
        public void move() {
            System.out.println(" Move Up -> (Y + 1) ");
        }
    },
    EAST(90){
        @Override
        public void move() {
            System.out.println(" Move Right -> (X + 1) ");
        }
    },
    WEST(270){
        @Override
        public void move() {
            System.out.println(" Move Left -> (X - 1) ");
        }
    },
    SOUTH(180){
        @Override
        public void move() {
            System.out.println(" Move Down -> (Y - 1) ");
        }
    };

    private final int degree;

    Direction (int degree) {
        this.degree = degree;
    }

    public int getDegree() {
        return this.degree;
    }

    public abstract void move();

}


