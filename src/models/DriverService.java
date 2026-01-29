package models;

public class DriverService {

    private static Driver[] drivers;

    public static void setDrivers(Driver[] driversArray) {
        drivers = driversArray;
    }

    public static Driver[] getDrivers() {
        return drivers;
    }

    public static Driver findFreeDriver() {
        for(Driver d : drivers) {
            if(d.isAvailable()) return d;
        }
        return null;
    }
}
