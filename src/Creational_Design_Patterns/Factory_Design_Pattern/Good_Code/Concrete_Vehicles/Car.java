package Creational_Design_Patterns.Factory_Design_Pattern.Good_Code.Concrete_Vehicles;

import Creational_Design_Patterns.Factory_Design_Pattern.Good_Code.Vehicle;

public class Car implements Vehicle {
    public void start() {
        System.out.println("Car is starting...");
    }
    public void stop() {
        System.out.println("Car is stopping...");
    }
}
