package Inheritance;

// Multilevel Inheritance Example

class Animal {

    void eat() {
        System.out.println("Animal is eating...");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking...");
    }
}

class BabyDog extends Dog {

    void weep() {
        System.out.println("BabyDog is weeping...");
    }
}

public class MultiLevelInheritanceDemo {

    public static void main(String[] args) {

        // Animal Object
        Animal a = new Animal();
        a.eat();

        System.out.println("----------------");

        // Dog Object
        Dog d = new Dog();
        d.bark();
        d.eat();

        System.out.println("----------------");

        // BabyDog Object
        BabyDog bd = new BabyDog();
        bd.weep();
        bd.bark();
        bd.eat();
    }
}
