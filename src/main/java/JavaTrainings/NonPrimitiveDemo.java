package JavaTrainings;

public class NonPrimitiveDemo {
        static void showNonPrimitives() {
            // String
            String name = "Pranay";
            System.out.println("String: " + name);

            // Array
            int[] numbers = {10, 20, 30, 40};
            System.out.println("Array element [0]: " + numbers[0]);
            System.out.println("Array length: " + numbers.length);

            // Object of Student class
            Student student1 = new Student();
            student1.id = 1;
            student1.name = "John Doe";
            System.out.println("Student ID: " + student1.id);
            System.out.println("Student Name: " + student1.name);
        }
    }

    // Example class (Non-primitive Object)
    class Student {
        int id;
        String name;
    }
