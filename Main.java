import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.*;

abstract class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void printInfo();

    public abstract String toFile();
}

class Student extends Person {
    private List<Double> grades;
    private List<String> subjects;

    public Student(String name, int age, List<Double> grades, List<String> subjects) {
        super(name, age);
        this.grades = grades;
        this.subjects = subjects;
    }

    @Override
    public void printInfo() {
        System.out.println("Student:");
        System.out.println(" Name: " + name);
        System.out.println(" Age: " + age);
        System.out.println(" Grades: " + grades);
        System.out.println(" Subjects attending: " + subjects);
        System.out.println();
    }
    @Override
    public String toFile() {
        return "STUDENT;" + name + ";" + age + ";" + grades + ";" + subjects;
    }
}

class Teacher extends Person {
    private double salary;
    private List<String> subjects;

    public Teacher(String name, int age, double salary, List<String> subjects) {
        super(name, age);
        this.salary = salary;
        this.subjects = subjects;
    }

    @Override
    public void printInfo() {
        System.out.println("Teacher:");
        System.out.println(" Name: " + name);
        System.out.println(" Age: " + age);
        System.out.println(" Salary: " + salary + " zl");
        System.out.println(" Subjects teaching: " + subjects);
        System.out.println();
    }
    @Override
    public String toFile() {
        return "TEACHER;" + name + ";" + age + ";" + salary + ";" + subjects;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Person> people = new ArrayList<>();

        people.add(new Student("Alex", 19,
                Arrays.asList(4.0, 4.5),
                Arrays.asList("Math", "Programming")
        ));

        people.add(new Teacher("John", 45, 3500,
                Arrays.asList("Math", "Programming")
        ));

        for (Person p : people) {
            p.printInfo();
        }

        SavePerson.save(people);
    }
}
