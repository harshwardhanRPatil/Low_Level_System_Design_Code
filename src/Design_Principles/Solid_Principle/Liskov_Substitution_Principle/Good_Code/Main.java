package Design_Principles.Solid_Principle.Liskov_Substitution_Principle.Good_Code;

import Design_Principles.Solid_Principle.Liskov_Substitution_Principle.Good_Code.Concert_Vehicle.Car;
import Design_Principles.Solid_Principle.Liskov_Substitution_Principle.Good_Code.Concert_Vehicle.Bicycle;


// weh have this as we are ficing the isse of the fail of add unncessary implemention in the calss we don't need
// It Prevents Runtime Crashes:
// now we can have  the only method that need in the enginner and not for on egninne

public class Main {
    public static void main(String[] args) {
        EngineVehicle car= new Car();
        car.startEngine();  // Output: Car-specific engine starting logic
        car.move();         // Output: Movement logic


        // Using NonEngineVehicle
        NonEngineVehicle bicycle = new Bicycle();
        bicycle.move();  // Output: Movement logic
    }
}
