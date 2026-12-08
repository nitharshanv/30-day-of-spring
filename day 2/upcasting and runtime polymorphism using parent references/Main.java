class Vehicle {
    public void start() {
        System.out.println("Vehicle is starting");
        // TODO
    }
}

class Car extends Vehicle {
    @Override
    public void start() {
        // TODO
        System.out.println("Car is starting");
    }
}

class ElectricCar extends Car {
    @Override
    public void start() {
        // TODO
        System.out.println("Electric motor is starting silently");    
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle vehicle = new Vehicle();
        Car car = new Car();
        ElectricCar electricCar = new ElectricCar();

        // Call start() on all three objects
        vehicle.start();
        car.start();
        electricCar.start();
    }
}