package Creational_Design_Patterns.Factory_Design_Pattern.Good_Code;


// fix os that we are using the fator foor this as we paass what vehical we want and get the object of it
// it also remove the if else part in the main code
// it also removee the OCP issue as now we canadd any new Vehicle withnout any issue

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle1 = VehicleFactory.getVehicle("Car");
        vehicle1.start();
        vehicle1.stop();
        Vehicle vehicle2 = VehicleFactory.getVehicle("Truck");
        vehicle2.start();
        vehicle2.stop();
        Vehicle vehicle3 = VehicleFactory.getVehicle("Bike");
        vehicle3.start();
        vehicle3.stop();
    }
}
