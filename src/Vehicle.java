public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    // Aggregation: an existing driver can be shared by several vehicles.
    public void assignDriver(Driver driver) {
        this.driver = driver;
    }

    // Composition example: the vehicle creates its own driver record.
    public void assignOwnedDriver(String name, String licenseNumber) {
        this.driver = new Driver(name, licenseNumber);
    }

    // Package-private: available to Main and tests in the same package.
    Driver getDriver() {
        return driver;
    }
}
