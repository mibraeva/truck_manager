package states;

import exceptions.TruckException;
import intefraces.State;
import models.Truck;

import java.util.Random;

public class OnRepair implements State {

    private  Random rnd = new Random();


    @Override
    public void startDriving(Truck truck) {

        int num = rnd.nextInt(2);
        if(num == 0) {
            truck.setStateObject(new OnBase());
            truck.setState("states.OnBase");
        } else {
            truck.setStateObject(new OnRoute());
            truck.setState("states.OnRoute");
        }

    }

    @Override
    public void startRepair(Truck truck) throws TruckException {
        throw new TruckException("Грузовик уже в ремонте");

    }

    @Override
    public void changeDriver(Truck truck) throws TruckException {
        throw new TruckException("Невозможно сменить водителя");
    }

}
