package Design_Principles.Solid_Principle.Liskov_Substitution_Principle.Ugly_Code.ImplementCar;

import Design_Principles.Solid_Principle.Liskov_Substitution_Principle.Ugly_Code.Vehicle;

public class Car extends Vehicle {
    @Override
    public void startEngine() {
        // Car-specific engine starting logic
    }
}
