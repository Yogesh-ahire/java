class Animal {
    String name;
    
    // Superclass constructor
    public Animal(String name) {
        this.name = name;
    }
    
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    
    public Dog(String name) {
        super(name);  // Calls Animal constructor
    }
    
    @Override
    public void makeSound() {
        super.makeSound();  // Calls Animal's makeSound method
        System.out.println("Dog barks");
    }
}

public class SuperKeyword {
    public static void main(String[] args) {
        Dog myDog = new Dog("Buddy");
        myDog.makeSound();  // Calls both Animal and Dog makeSound
    }
}
