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

    void openBoot() {
        System.out.println("Opening the boot of the electric car");
    }
}

class ElectricCar extends Car {
    @Override
    public void start() {
        System.out.println("Electric car starting");
    }

    void chargeBattery() {
        System.out.println("Charging the battery of the electric car");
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

        Vehicle vehicle = new ElectricCar();

// TODO: Check whether vehicle is a Car

if(vehicle instanceof Car) {
    System.out.println("Vehicle is a Car");
} else {
    System.out.println("Vehicle is not a Car");
    Car car = (Car) vehicle;
    car.openBoot();
}


// TODO: Check whether vehicle is an ElectricCar
if(vehicle instanceof ElectricCar) {
    System.out.println("Vehicle is an ElectricCar");
} else {
    System.out.println("Vehicle is not an ElectricCar");
    ElectricCar electricCar = (ElectricCar) vehicle;
    electricCar.chargeBattery();
}
    }
}