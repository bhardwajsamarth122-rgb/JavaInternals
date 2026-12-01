package Stream.Example1;

import java.util.ArrayList;
import java.util.List;

public class UsingStream {

    private static void fill(List<Employee> employees) {
        employees.addAll(
                List.of(
                new Employee("Rahul Sharma", 101L, 65000L),
                new Employee("Rahul Verma", 102L, 45000L),
                new Employee("Amit Singh", 103L, 72000L),
                new Employee("Priya Sharma", 104L, 48000L),
                new Employee("Neha Gupta", 105L, 55000L),
                new Employee("Rohit Kumar", 106L, 42000L),
                new Employee("Anjali Mehta", 107L, 85000L),
                new Employee("Vikas Yadav", 108L, 38000L),
                new Employee("Sneha Kapoor", 109L, 62000L),
                new Employee("Karan Malhotra", 110L, 50000L),
                new Employee("Pooja Agarwal", 111L, 91000L),
                new Employee("Arjun Patel", 112L, 47000L),
                new Employee("Simran Kaur", 113L, 58000L),
                new Employee("Deepak Mishra", 114L, 35000L),
                new Employee("Meera Joshi", 115L, 78000L),
                new Employee("Nitin Chauhan", 116L, 44000L),
                new Employee("Kavita Rao", 117L, 68000L)
        )
        );
    }

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        fill(employees);
        List<String> res = employees.stream()
                .filter(x -> x.getSalary() >= 50000)
                .map(Employee::getName)// or x -> x.getName()
                .toList();
        for (String name : res) {
            System.out.println(name);
        }
    }
}


