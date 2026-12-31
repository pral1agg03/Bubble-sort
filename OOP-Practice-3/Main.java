public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        Driver dana = new Driver("Dana");

        car.setDriver(dana);
        car.drive();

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

class Car extends Vehicle {
    private final Engine engine = new Engine();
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
        move();
    }
}
