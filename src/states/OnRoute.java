package states;

import exceptions.TruckException;
import intefraces.State;
import models.Truck;

public class OnRoute implements State {

    @Override
    public void startDriving(Truck truck) throws TruckException {
            throw  new TruckException("Грузовик уже в пути");
    }

    @Override
    public void startRepair(Truck truck) throws TruckException {
        truck.setStateObject(new OnRepair());
        truck.setState("states.OnRepair");
        System.out.println("Грузовик отправлен в ремонт");
    }

    @Override
    public void changeDriver(Truck truck) throws TruckException {
        throw new TruckException("Грузовик уже в пути, невозможно сменить водителя");
    }
}
