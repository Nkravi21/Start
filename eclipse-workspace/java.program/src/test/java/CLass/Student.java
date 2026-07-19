package CLass;

public class Student {
    String name;
    int id;



    public static void main(String[] args) {

        // Create object using reference
        Student s = new Student();

        // Initialize using object reference
        s.name = "Ravi";
        s.id = 101;

        // Print values
        System.out.println(s.name);
        System.out.println(s.id);
    }
}

