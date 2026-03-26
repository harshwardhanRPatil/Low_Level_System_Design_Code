package Design_Principles.Solid_Principle.Liskov_Substitution_Principle.Ugly_Code.ImplementCar;

import Design_Principles.Solid_Principle.Liskov_Substitution_Principle.Ugly_Code.Vehicle;

public class Bicycle extends Vehicle {
    @Override
    public void startEngine() {
        // Car-specific engine starting logic
        // Problem: Bicycles don't have engines!
        throw new UnsupportedOperationException("Bicycles don't have engines");
    }
}
