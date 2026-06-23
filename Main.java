class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {

    public Student(String name, int age) {
        super(name, age);
    }

    @Override
    public void display() {
        System.out.println("Student Details");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
    }
}

public class Main {
    public static void main(String[] args) {

        // Array
        int[] marks = {75, 82, 90, 68, 88};

        System.out.println("Student Marks:");

        // Loop and Condition
        for (int mark : marks) {
            System.out.println(mark);

            if (mark >= 80) {
                System.out.println("Grade: A");
            } else {
                System.out.println("Grade: B");
            }
        }

        System.out.println();

        // Objects
        Person p = new Person("Rahul", 25);
        Student s = new Student("Anita", 20);

        // Polymorphism
        Person ref = new Student("Kiran", 21);

        p.display();
        System.out.println();

        s.display();
        System.out.println();

        ref.display();
    }
}