package DataStructure_java_dsa;

public class Main {
    public static void main(String[] args) {
        // Create student object
        getter_setter_example s1 = new getter_setter_example("Vikas", 20, 85.5);

        // Access data using getters
        System.out.println("Name: " + s1.getName());
        System.out.println("Age: " + s1.getAge());
        System.out.println("Marks: " + s1.getMarks());

        // Update data using setters
        s1.setAge(21);      // valid
        s1.setMarks(105);   // invalid, rejected
        s1.setMarks(95);    // valid

        System.out.println("Updated Age: " + s1.getAge());
        System.out.println("Updated Marks: " + s1.getMarks());
    }

}
