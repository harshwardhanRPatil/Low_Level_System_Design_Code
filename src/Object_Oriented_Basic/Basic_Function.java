package Object_Oriented_Basic;


// we have to declare the absracr at class to ahve it
abstract class A {
    public abstract void engin();
}

// if i have a abstace classs onheret then i need to overide it
class B extends A {
    @Override
    public void engin() {

    }
}

// if i dont' then need to declare it as abstract
abstract class C extends A {

}

// so the class that extedn it need to define it now
class D extends C {
    @Override
    public void engin() {

    }
}

abstract class Animal {
    // This method has no body! It's just a rule.
    public abstract void makeSound();

    public void sleep() {
        System.out.println("sleep...");
    }
}

class Dog extends Animal {
    // The child class MUST fill in the missing code
    @Override
    public void makeSound() {
        System.out.println("Woof! Woof!");
    }

    @Override
    public void sleep() {
        System.out.println("Zzzzz...");
    }

    public void leg() {
        System.out.println("dog have 4 leg");
    }
}

public class Basic_Function {
    public static void main(String[] args) {
        // ❌ BAD: This will cause a compiler error!
        // Animal myAnimal = new Animal();

        // ✅ GOOD: Declare as Animal, but instantiate as Dog
        Animal myDog = new Dog();
        myDog.makeSound();
        myDog.sleep();
//        myDog.leg();
        // few point to note if i call the method not in declasre in anamizal we get compile time error
        // if we call a method decalere i both then we have use the actual object created in memory

        //  The ClassCastException
//          Animal mySecretCat = new Cat(); // Let's pretend you made a Cat class

//          The compiler allows this because a Cat is an Animal.
//          BUT at runtime, Java realizes mySecretCat is NOT a Dog.
//          CRASH! -> java.lang.ClassCastException
//
//          Dog myFakeDog = (Dog) mySecretCat;
//          myFakeDog.leg();
    }
}
