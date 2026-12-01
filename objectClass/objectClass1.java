package objectClass;

public class objectClass1 {
    public static void main(String[] args) {
        Student s = new Student("Samarth", 12);
        System.out.println(s.toString());
        Student s2 = new Student("Samarth", 12);

        System.out.println(s.equals(s2));
    }
}

class Student {
    int age;
    String name;

    public Student (String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return """
                Name : %s
                age : %d
                """.formatted(name, age);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(obj == null) return false;
        if(obj.getClass() != this.getClass()) return false;
       Student s = (Student) obj;
       return (s.name.equals(this.name) && s.age == this.age);
    }
}
