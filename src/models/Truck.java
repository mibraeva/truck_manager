package models;

import exceptions.TruckException;
import intefraces.State;

public class Truck {

    private int id;
    private String name;
    private String driver;
    private String state;
    private transient State stateObject;
    private Driver freeDriver;


    public void changeDriver() {
        try{
            stateObject.changeDriver(this);
        } catch (TruckException e) {
            System.out.println(e.getMessage());
        }
    }

    public void startDriving() {
        try{
            stateObject.startDriving(this);
        }catch (TruckException e) {
            System.out.println(e.getMessage());
        }
    }

    public  void startRepair() {
        try{
            stateObject.startRepair(this);
        } catch (TruckException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Truck{" +
                "driver: " + driver +
                ", id: " + id +
                ", name: " + name +
                ", state: " + state +
                '}';
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }



    public void setStateObject(State stateObject) {
        this.stateObject = stateObject;
    }

    public void setFreeDriver(Driver freeDriver) {
        this.freeDriver = freeDriver;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDriver() {
        return driver;
    }
}
