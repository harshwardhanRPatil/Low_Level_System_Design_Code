package Creational_Design_Patterns.Builder_Design_Pattern.Ugly_Code;


// bad part is that we have to have multiple constructor and it not to ahve the allocation propert as we anot aware wat we are adding
public class Main {
    public static void main(String[] args) {
        Car car = new Car("V8", 4, 5, "Red", true, false);
    }
}
