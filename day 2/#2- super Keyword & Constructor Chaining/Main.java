
class Vehicle {
    protected String brand;

    Vehicle(String brand) {
        this.brand = brand;
        System.out.println("Vehicle created with brand: " + brand);
    }
    void dummyFunction() {
        System.out.println("This is a dummy function in Vehicle class.");
    }
}

class Car extends Vehicle {
    protected int numberOfDoors;

    Car(String brand, int numberOfDoors) {
        super(brand); // Call parent constructor
        this.numberOfDoors = numberOfDoors; // Initialize numberOfDoors
         System.out.println("Car created with brand: " + brand + ", doors: " + numberOfDoors);
        // Call parent constructor
        // Initialize numberOfDoors
    }
}

class ElectricCar extends Car {
    private int batteryCapacity;

    ElectricCar(String brand, int doors, int batteryCapacity) {
        super(brand, doors); // Call Car constructor
        this.batteryCapacity = batteryCapacity; // Initialize batteryCapacity
        System.out.println("ElectricCar created with brand: " + brand + ", doors: " + doors + ", battery capacity: " + batteryCapacity);
        // Call Car constructor
        // Initialize batteryCapacity
    }

    void display() {
       
        System.out.println("Brand: " + brand);
        System.out.println("Doors: " + numberOfDoors);
        System.out.println("Battery: " + batteryCapacity + " kWh");

    }
}

public class Main {
    public static void main(String[] args) {
        // Create ElectricCar
        // Display details
        Vehicle vehicle = new ElectricCar("Tesla", 4, 100);
        vehicle.dummyFunction(); // This will work because Vehicle class has dummyFunction

        ElectricCar myElectricCar = new ElectricCar("Tesla", 4, 100);
        myElectricCar.display();
    }
}
