package Creational_Design_Patterns.Factory_Design_Pattern.Good_Code.Concrete_Vehicles;

import Creational_Design_Patterns.Factory_Design_Pattern.Good_Code.Vehicle;

public class Bike implements Vehicle {
    public void start() {
        System.out.println("Bike is starting...");
    }
    public void stop() {
        System.out.println("Bike is stopping...");
    }
}
