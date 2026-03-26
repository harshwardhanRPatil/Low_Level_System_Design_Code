package Creational_Design_Patterns.Factory_Design_Pattern.Ugly_Code;


import Creational_Design_Patterns.Factory_Design_Pattern.Ugly_Code.Concrete_Vehicles.Car;
import Creational_Design_Patterns.Factory_Design_Pattern.Ugly_Code.Concrete_Vehicles.Bike;



// isseu is that if we add new vihical it add more the if -else make it fat code
// It break the OCP as they are not open for extention
public class Main {
    public static void main(String[] args) {
        String vehicleType = "Truck"; // Imagine this value is dynamic
        Vehicle vehicle;
        if (vehicleType.equals("Car")) {
            vehicle = new Car();
        } else if (vehicleType.equals("Bike")) {
            vehicle = new Bike();
        } else {
            throw new IllegalArgumentException("Unknown vehicle type");
        }
        vehicle.start();
        vehicle.stop();
    }
}
