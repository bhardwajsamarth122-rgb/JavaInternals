package PillarOFOOP.Inhertence.multiLevelInheritance;



import java.util.List;

public class MultiLevelInheritance {
    public static void main(String[] args) {
        Graduate s1 = new Graduate();
        s1.name = "Samarth Bhardwaj";
        s1.age = 23;
        s1.subjects =  List.of("Math", "Physics", "Chemistry");
        s1.id = 101L;
        s1.collegeName = "AKGEC";
        s1.branch = "CSIT";

        s1.introduce();
        try{
            Thread.sleep(2000);
        } catch (Exception ignored){}

        s1.aboutSchooling();
        try{
            Thread.sleep(2000);
        } catch (Exception ignored){}

        s1.CollegeDetail();

    }
}

class person{
    String name;
    int age;

    public void introduce() {
        System.out.println("Name : " + name);
        System.out.println("age : " + age);
    }

}

class Student extends person {
    List<String> subjects;
    Long id;

    public void aboutSchooling() {
        System.out.println("Student ID " + id);
        System.out.println("Subjects : " + subjects);
    }
}

class Graduate extends Student {
    String collegeName;
    String branch;

    public void CollegeDetail() {
        System.out.println("College Name : " + collegeName);
        System.out.println("Branch Name : " + branch);
    }
}


