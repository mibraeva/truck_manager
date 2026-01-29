package tasks;

import models.Driver;
import models.Truck;



public class Task1 {

    public static  void printTruck(Truck[] trucks) {

        System.out.println(" # |      Truck       |    Driver     |   State  ");
        System.out.println("- -| - - - - - - - -  | - - - - - - - | - - - - - - - - ");
        for(Truck t : trucks) {
            System.out.printf("%-2d | %-16s | %-13s | %s\n",
                    t.getId(),
                    t.getName(),
                    t.getDriver(),
                    t.getState());

        }
        System.out.println();

    }

    public static void printDrivers(Driver[] drivers) {

        System.out.println(" # |      Driver    |   Truck   ");
        System.out.println("- -| - - - - - - - -| - - - - - - ");
        for (Driver d : drivers) {
            System.out.printf("%-2d | %-15s|\n",
                    d.getId(),
                    d.getName());
        }

    }





}
