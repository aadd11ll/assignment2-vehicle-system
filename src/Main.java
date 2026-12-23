public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2004, 4, "petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2010, true);
        Truck truck = new Truck("Volvo", 2022, 2000, 4);

        Driver sharedDriver = new Driver("Adil", "DL001");

        // Car and Truck share the same independent driver object.
        car.assignDriver(sharedDriver);
        truck.assignDriver(sharedDriver);

        // Motorcycle creates its own driver record.
        motorcycle.assignOwnedDriver("Aslan", "AB002");

        Vehicle[] vehicles = {car, motorcycle, truck};
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            Driver d = vehicle.getDriver();
            if (d != null) {
                d.displayDriverInfo();
            } else {
                System.out.println("No driver assigned");
            }
            System.out.println();
        }
    }
}
