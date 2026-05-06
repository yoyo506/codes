
class Animal {
    String name;

    void eat() {
        System.out.println(name + " is eating.");
    }

    void sleep() {
        System.out.println(name + " is sleeping.");
    }
}


class Dog extends Animal {

    void bark() {
        System.out.println(name + " is barking.");
    }

    void display() {
        
        eat();
        sleep();
        bark();
    }
}


public class InheritanceDemo {
    public static void main(String[] args) {

        Dog d = new Dog();

        
        d.name = "Buddy";

        
        d.display();
    }
}