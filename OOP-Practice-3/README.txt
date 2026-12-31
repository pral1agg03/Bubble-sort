OOP PRACTICE  |  CLASS RELATIONSHIPS IN JAVA

PART 1  |  Comparison table

+--------------+-------------------------+----------------------------+----------------------------+
| Feature      | Inheritance             | Composition                | Aggregation                |
+--------------+-------------------------+----------------------------+----------------------------+
| Relationship | IS-A                    | HAS-A (owns a part)        | HAS-A (uses an independent |
|              |                         |                            | object)                    |
+--------------+-------------------------+----------------------------+----------------------------+
| Purpose      | Define a more specific  | Build an object from parts | Connect objects that can   |
|              | type.                   | it owns.                   | exist separately.          |
+--------------+-------------------------+----------------------------+----------------------------+
| Example      | A Car is a Vehicle.     | Each Car owns its own      | A Car has a Driver who can |
|              |                         | Engine.                    | leave.                     |
+--------------+-------------------------+----------------------------+----------------------------+
| Lifetime     | A Car is one object. It | The Engine belongs to one  | The Driver can exist       |
|              | is also a Vehicle.      | Car for the life of that   | before joining a Car and   |
|              |                         | Car in this model.         | after leaving it.          |
+--------------+-------------------------+----------------------------+----------------------------+
| Java code    | Car extends Vehicle     | private final Engine       | private Driver driver;     |
|              |                         | engine = new Engine();     | car.setDriver(dana);       |
+--------------+-------------------------+----------------------------+----------------------------+
| In the demo  | Car calls move() from   | Car starts its own Engine  | After car.removeDriver(),  |
|              | Vehicle.                | by calling engine.start(). | dana.walk() still works.   |
+--------------+-------------------------+----------------------------+----------------------------+

PART 2  |  Running the example

Run Main.main() in IntelliJ IDEA or use these commands in the project folder.

    javac Main.java
    java Main

Expected output

    Dana is at the wheel.
    The engine starts.
    The vehicle is moving.
    Dana walks home.

In this model, the car keeps the same engine throughout its life. The driver can leave
and still act independently. The two relationships differ in who owns the object.
