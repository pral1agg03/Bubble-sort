Type        | Relation | Example                | In Main.java
------------|----------|------------------------|-----------------------------------
Inheritance | is a     | A car is a vehicle.    | Car inherits move() from Vehicle.
Composition | has a    | A car owns its engine. | Each Car creates its own Engine.
Aggregation | has a    | A car has a driver.    | main() passes Dana to setDriver().

Dana exists separately from the car, so dana.walk() still works after car.removeDriver().
