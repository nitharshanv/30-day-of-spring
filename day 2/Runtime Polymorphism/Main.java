class Vehicle {
    public void start() {
        System.out.println("Vehicle starting");
    }
}

class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("Car starting");
    }
}

class ElectricCar extends Car {
    @Override
    public void start() {
        System.out.println("Electric car starting");
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle(),
            new Car(),
            new ElectricCar()
        };

        // TODO: Use a loop to call start()
        // on every vehicle

        for (Vehicle vehicle : vehicles) {
            vehicle.start();
        }
    }
}