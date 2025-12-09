package DataStructure_java_dsa;


public class getter_setter_example {

    // Private variables (data hiding)
    private String name;
    private int age;
    private double marks;

    // Constructor
    public getter_setter_example(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age (we can add condition)
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative!");
        }
    }

    // Getter for marks
    public double getMarks() {
        return marks;
    }

    // Setter for marks (we can limit marks to 0-100)
    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Marks must be between 0 and 100!");
        }
    }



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

}


