import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

// Custom Exception
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class CollectionsDemo {

    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }
        System.out.println("Valid Age: " + age);
    }

    public static void main(String[] args) {

        // ArrayList Example
        ArrayList<String> students = new ArrayList<>();
        students.add("Rahul");
        students.add("Anita");
        students.add("Kiran");

        System.out.println("ArrayList:");
        for (String student : students) {
            System.out.println(student);
        }

        // HashMap Example
        HashMap<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Rahul");
        studentMap.put(102, "Anita");
        studentMap.put(103, "Kiran");

        System.out.println("\nHashMap:");
        for (Integer id : studentMap.keySet()) {
            System.out.println(id + " -> " + studentMap.get(id));
        }

        // HashSet Example
        HashSet<String> courses = new HashSet<>();
        courses.add("Java");
        courses.add("Python");
        courses.add("Java"); // Duplicate value

        System.out.println("\nHashSet:");
        for (String course : courses) {
            System.out.println(course);
        }

        // Try-Catch Example
        System.out.println("\nException Handling:");

        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero.");
        }

        // Custom Exception Example
        System.out.println("\nCustom Exception:");

        try {
            checkAge(16);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}