# Vehicle Management System

Assignment 2 — Object-Oriented Programming in Java.

## About the project

This program creates three types of vehicles: a car, a motorcycle and a truck. Each vehicle has its own information and can have a driver. The program starts each engine, shows the vehicle information, stops the engine and displays the driver information.

## Classes

| Class | What it does |
| --- | --- |
| `Vehicle` | Stores the brand, year and driver. |
| `Car` | Adds the number of doors and fuel type. |
| `Motorcycle` | Stores whether the motorcycle has a sidecar. |
| `Truck` | Stores the capacity and number of axles. |
| `Driver` | Stores the driver's name and license number. |
| `Main` | Creates the objects and runs the program. |

## OOP concepts

- **Inheritance:** Car, Motorcycle and Truck extend Vehicle. They use its common fields and methods.
- **Abstraction:** Vehicle is an abstract class. It defines the engine methods that each subclass must implement.
- **Overriding:** each vehicle has its own version of the engine methods and `displayInfo()`.
- **Polymorphism:** different types of vehicles are stored in one `Vehicle[]` array and processed in a loop.
- **Encapsulation:** private fields protect data, protected fields can be used by subclasses, and public methods provide access to objects. The `getDriver()` method has no access modifier, so it can be used within the same package.
- **Aggregation:** the car and truck share the same driver.
- **Composition:** the motorcycle creates its own driver record. This shows the idea of ownership, although the code does not prevent that record from being shared later.

## Class diagram

![UML class diagram](docs/uml-diagram.png)

## How to run

Open a terminal in the project folder. Make sure Java JDK is installed.

```bash
cd src
javac *.java
java Main
```

## Program output

![Program output](docs/screenshots/program-output.png)

[Console output as text](docs/program-output.txt)

## Testing

From the project folder:

```bash
mkdir -p out
javac -d out src/*.java tests/*.java
java -cp out VehicleSystemTest
```

All 17 automated checks passed. A separate test also confirmed that the program handles a vehicle without a driver.

[Test results](docs/test-results.txt)

## Git branches

- `main` — finished project
- `feature/vehicle` — vehicle classes
- `feature/driver` — driver and vehicle connections
- `feature/main` — main program and tests
- `feature/docs` — documentation

## Reflection

Inheritance makes the code easier to write because the brand and year only need to be declared once in Vehicle. Overriding lets each vehicle show its own information and engine messages. Using a Vehicle array also makes it possible to process all three types in one loop.

Protected and default access can be confusing at first. Protected fields can be used in subclasses, while methods with no access modifier are available in the same package. Private fields and methods help control how data is accessed. The null check prevents errors when a vehicle has no driver.
