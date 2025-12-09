package DataStructure_java_dsa;

class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}

public class polymorphism_overriding {

    public static void main(String[] args) {
        Animal a;  // reference of parent

        a = new Dog();
        a.sound();    // Dog barks

        a = new Cat();
        a.sound();    // Cat meows
    }
}
