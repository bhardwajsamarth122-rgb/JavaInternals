package ImmutableClass;

public class ImmutableClass1 {
    public static void main(String[] args) {

        College college = new College("AKGEC", "ABC road, Ghaziabad");

        Student s = new Student(12, "Samarth Bhardwaj", college);
        s.printDetails();
        // Shallow copy (Reference Address is been sent)
        s.getCollege().name = "AKG";
        // later i have changed the constructor to
        // Now it is returning the new copy of an object of the College !!

        s.printDetails(); // proves that it is still mutable, because the College name is Changed

    }
}

final class Student {
    private final int age;
    private final String name;
    private final College college;

    Student (int age, String name, College college) {
        this.age = age;
        this.name = name;
        this.college = college;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public College getCollege() {
        return new College(this.college.name, this.college.address);
    }

    void printDetails() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("College Details : ");
        System.out.println("College Name : " + college.getName());
        System.out.println("College Address : " + college.getAddress());
    }

}

class College {
    String name;
    String address;

    public College(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }
}

