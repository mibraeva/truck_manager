import models.Driver;
import models.DriverService;
import states.OnBase;
import states.OnRepair;
import states.OnRoute;
import models.Truck;
import tasks.Task1;
import util.FileUtil;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Truck[] trucks = FileUtil.readTruck();
        Driver[] drivers = FileUtil.readDrivers();

        DriverService.setDrivers(drivers);
        Truck truck = trucks[0];
        truck.setStateObject(new OnBase());
        truck.changeDriver();
        truck.startDriving();
        truck.startRepair();

        System.out.println(truck);

        for(Driver d : drivers) {
            System.out.println(d.getName() + " - " + d.isAvailable());
        }

        truck.setStateObject(new OnRepair());
        for(int i = 0; i < 5; i++) {
            truck.startDriving();
            System.out.println(truck.getState());
            truck.setStateObject(new OnRepair());
        }
    }


    private static void print(String str) {
        System.out.println(str);
    }

}