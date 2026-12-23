import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VehicleSystemTest {
    private static int checks;

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        checks++;
        System.out.println("PASS: " + message);
    }

    private static String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(output)) {
            System.setOut(capture);
            action.run();
        } finally {
            System.setOut(original);
        }
        return output.toString();
    }

    public static void main(String[] args) {
        Car car = new Car("Toyota", 2004, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2010, true);
        Truck truck = new Truck("Volvo", 2022, 2000, 4);

        check(capture(car::displayInfo).contains("Year: 2004"), "Car constructor chains to Vehicle");
        check(capture(car::displayInfo).contains("Doors: 4") &&
                capture(car::displayInfo).contains("Fuel Type: petrol"), "Car-specific fields");
        check(capture(motorcycle::displayInfo).contains("Has Sidecar: true"), "Motorcycle-specific field");
        check(capture(truck::displayInfo).contains("Capacity: 2000.0") &&
                capture(truck::displayInfo).contains("Number of Axles: 4"), "Truck-specific fields");

        Vehicle[] vehicles = {car, motorcycle, truck};
        String[] names = {"Car", "Motorcycle", "Truck"};
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle vehicle = vehicles[i];
            check(capture(vehicle::startEngine).contains(names[i] + " engine started"),
                    names[i] + " startEngine override");
            check(capture(vehicle::stopEngine).contains(names[i] + " engine stopped"),
                    names[i] + " stopEngine override");
        }

        check(car.getDriver() == null, "Unassigned vehicle has no driver");
        Driver driver = new Driver("Adil", "DL001");
        car.assignDriver(driver);
        truck.assignDriver(driver);
        check(car.getDriver() == truck.getDriver(), "Two vehicles share a single Driver instance");
        motorcycle.assignOwnedDriver("Aslan", "AB002");
        check(motorcycle.getDriver() != null && motorcycle.getDriver() != driver,
                "Motorcycle creates a separate Driver instance");
        check(capture(motorcycle.getDriver()::displayDriverInfo).contains("License Number: AB002"),
                "Driver information");
        car.assignDriver(null);
        check(car.getDriver() == null && truck.getDriver() == driver, "Removing one association preserves the other");
        String output = capture(() -> Main.main(new String[0]));
        check(output.contains("Car engine started") && output.contains("Motorcycle engine started") &&
                output.contains("Truck engine started"), "Main processes all vehicle types");
        int firstAdil = output.indexOf("Name: Adil");
        check(firstAdil >= 0 && output.indexOf("Name: Adil", firstAdil + 1) >= 0 &&
                output.contains("Name: Aslan"), "Main displays shared and separate drivers");
        System.out.println("All " + checks + " checks passed.");
    }
}
