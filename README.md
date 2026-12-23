# Vehicle Management System — Assignment 2

A Java console application demonstrating object-oriented programming with vehicles and drivers. It creates a car, a motorcycle and a truck, assigns drivers, and processes the vehicles through a common array.

## Class hierarchy

![UML class diagram](docs/uml-diagram.png)

| Class | Responsibility |
| --- | --- |
| `Vehicle` | Abstract superclass with shared brand, year, driver and engine operations. |
| `Car` | Adds doors and fuel type. |
| `Motorcycle` | Adds a sidecar flag. |
| `Truck` | Adds capacity and number of axles. |
| `Driver` | Stores the driver's name and license number. |
| `Main` | Creates and associates objects, then processes a polymorphic array. |

### OOP concepts

- **Inheritance:** all three vehicle types extend `Vehicle`. The constructor of each subclass calls `super(brand, year)`, so common fields are initialized in one place.
- **Abstraction:** `Vehicle` declares abstract `startEngine()` and `stopEngine()` methods, leaving the specific behavior to subclasses. Its concrete `displayInfo()` provides shared output.
- **Overriding:** subclasses implement their own engine messages and extend `displayInfo()` using `super.displayInfo()`.
- **Polymorphism:** `Vehicle[]` holds different vehicle types. The actual object's overridden method executes at runtime.
- **Encapsulation:** subclass and driver fields are private. The common brand and year are protected, and the driver reference is private. Methods that need external access are public; `getDriver()` uses default (package-private) access within the shared package.
- **Association:** vehicles hold a reference to a driver. An existing driver is shared by the car and truck (aggregation). The motorcycle creates a driver record internally (a simple composition example by ownership convention). The getter exposes the reference, so exclusive ownership is not enforced by Java's type system.

## Compile and run

Requires a JDK. From the repository root:

```sh
cd src
javac *.java
java Main
```

## Program output

![Program output](docs/screenshots/program-output.png)

The full [console transcript](docs/program-output.txt) is also available.

## Testing

From the repository root:

```sh
mkdir -p out
javac -Xlint:all -d out src/*.java tests/*.java
java -cp out VehicleSystemTest
```

The tests cover subclass-specific fields, constructor chaining, overridden engine methods, polymorphic arrays, driver sharing, driver creation and null assignments. See [test results](docs/test-results.txt).

## Git workflow

The project is organized into four feature branches: `feature/vehicle`, `feature/driver`, `feature/main`, and `feature/docs`. The `main` branch contains the integrated release.

## Reflection

Inheritance simplifies this system because brand, year and common methods are defined only once in Vehicle. Each subclass adds its own data and overrides the engine methods. Calling the same method on different Vehicle objects shows how polymorphism allows the main program to process all vehicle types using one loop.

Protected and package-private access have different purposes: protected members can be accessed by subclasses and classes in the same package, while a package-private method is accessible inside its package. Keeping the driver field private and accessing it through methods helps keep responsibilities separate. Checking for null also matters because a vehicle might not have a driver assigned.
