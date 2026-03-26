package Creational_Design_Patterns.Factory_Design_Pattern.Good_Code;


//  this will help us to create the viehcal and then usingg this we will address the 2 main issue with the code
// OCP and DSP as now we are not tight couple and SRP

import Creational_Design_Patterns.Factory_Design_Pattern.Good_Code.Concrete_Vehicles.Car;
import Creational_Design_Patterns.Factory_Design_Pattern.Good_Code.Concrete_Vehicles.Bike;

public class VehicleFactory {
     public static Vehicle getVehicle(String vehicleType) {
         if (vehicleType.equals("Car")) {
             return new Car();
         } else if (vehicleType.equals("Bike")) {
             return new Bike();
         } else {
             throw new IllegalArgumentException("Unknown vehicle type");
         }
     }
}
