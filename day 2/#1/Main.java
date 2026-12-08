class Vehicle {
    // Write fields here
protected String make;
    protected String speed;
    private String doors;
    protected int numberOfDoors;
    // Write start() method
    public void start() {
        System.out.println("Vehicle is starting");
    }
    

    
}

class Car extends Vehicle {
  
    Car(int numberOfDoors, String make, String speed) {
        
        this.numberOfDoors = numberOfDoors;
        this.make = make;
        this.speed = speed;
    }

    // Add displayCarDetails()
    public void displayCarDetails() {
        System.out.println("Car Make: " + make);
        System.out.println("Car Speed: " + speed);
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

public class Main {
    public static void main(String[] args) {
        // Create Car object
        Car car = new Car(4,"Toyota", "120 km/h");
     
        car.displayCarDetails();
    }
}