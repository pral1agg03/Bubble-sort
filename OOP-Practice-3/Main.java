public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        Driver dana = new Driver("Dana");

        car.setDriver(dana);
        car.drive();

        // The driver can still act independently after leaving the car.
        car.removeDriver();
        dana.walk();
    }
}

class Vehicle {
    public void move() {
        System.out.println("The vehicle is moving.");
    }
}

class Engine {
    public void start() {
        System.out.println("The engine starts.");
    }
}

class Driver {
    private final String name;

    public Driver(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void walk() {
        System.out.println(name + " walks home.");
    }
}

// 1. Inheritance. A car is a vehicle and inherits move().
class Car extends Vehicle {
    // 2. Composition. Each car creates and owns its own engine.
    private final Engine engine = new Engine();

    // 3. Aggregation. A driver exists independently of the car.
    private Driver driver;

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void removeDriver() {
        this.driver = null;
    }

    public void drive() {
        if (driver == null) {
            System.out.println("The car needs a driver.");
            return;
        }

        System.out.println(driver.getName() + " is at the wheel.");
        engine.start();
        move(); // Inherited from Vehicle.
    }
}
