package Object_Oriented_Basic;


/*
    Use teh static when we ee to use the constanst like radui or som,e think like this
 */

// Classes: Only inner classes can be static.

class OuterClass {

    // A Static Inner Class
    public static class InnerClass {
        public void sayHi() {
            System.out.println("Hi from the inside!");
        }
    }
}

class Player {
    // INSTANCE VARIABLE: Every player gets their own unique name
    public String name;

    // STATIC VARIABLE: There is only ONE playerCount shared by the whole class
    public static int playerCount = 0;

    public Player(String name) {
        this.name = name;
        playerCount++; // Every time a new player is born, increase the shared total
    }
}

/*
    Now we deal with the static method and how we create object and class them
 */
class Robot {
    public String name;

    public Robot(String name) {
        this.name = name;
    }

    // 1. NORMAL METHOD: Belongs to the specific object
    public void sayHello() {
        System.out.println("Hello, my name is " + this.name);
    }

    // 2. STATIC METHOD: Belongs to the Robot class itself
    public static void announceRule() {
        System.out.println("All robots must obey humans.");
    }
    /*
    this isse as we can't use the non-static vaiable as ther are use by the respective objehct
    static method can't be overide in any condition
    so if i refer or overwitde it in lover class and then thry to call it take the method from the original static class

     public static void printName() {
        // ❌ COMPILER ERROR!
        // Java says: "Non-static field 'name' cannot be referenced from a static context"
        System.out.println(name);

        // ❌ COMPILER ERROR!
        // You cannot use 'this' inside a static method either, because there is no object!
        System.out.println(this.name);
    }
     */

}



public class Static_Constructor {
    public static void main(String[] args) {

        Player player1 = new Player("Alice");
        Player player2 = new Player("Bob");
        System.out.println("Total Players: " + Player.playerCount);
        // Even if we do this (which is bad practice), it points to the exact same shared number:
        System.out.println(player1.playerCount); // Output: 2
        System.out.println(player2.playerCount); // Output: 2


        // for the stativc method useage

        Robot wallE = new Robot("WALL-E");
        Robot r2d2 = new Robot("R2-D2");

        // Calling the instance methods (using the object)
        wallE.sayHello();
        r2d2.sayHello();

        // Calling the static method (using the Class name)
        Robot.announceRule();

        // We don't need to create an OuterClass object first!
        OuterClass.InnerClass myInner = new OuterClass.InnerClass();
        // we need to have a object as our sayHi is not a staci so we need to have object for the inner
        ///  i have the sayHi as the static then i no need to have a o ject and can alss it like
        // OuterClass.InnerClass.sayHiDirectly()
        myInner.sayHi();
    }
}


