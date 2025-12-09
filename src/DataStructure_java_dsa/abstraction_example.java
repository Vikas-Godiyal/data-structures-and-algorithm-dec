package DataStructure_java_dsa;
// Abstract class
abstract class Animal1 {
    // Abstract method (no body)
    abstract void sound();

    // Normal method
    void eat() {
        System.out.println("Animal is eating");
    }
}

// Subclass 1
class doggy extends Animal1 {
    void sound() {
        System.out.println("Dog barks");
    }
}

// Subclass 2
class Caty extends Animal1 {
    void sound() {
        System.out.println("Cat meows");
    }
}

public class abstraction_example {
    public static void main(String[] args) {
        Animal a;

        a = new Animal();
        a.sound(); // Dog barks
//        a.eat();   // Animal is eating

        a = new Cat();
        a.sound(); // Cat meows
    }
}
