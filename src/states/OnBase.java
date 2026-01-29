package states;

import com.sun.source.tree.BreakTree;
import intefraces.State;
import models.Driver;
import models.DriverService;
import models.Truck;
import util.FileUtil;

public class OnBase implements State {

    @Override
    public void startDriving(Truck truck)  {
        truck.setStateObject(new OnRoute());
        truck.setState("states.OnRoute");
        System.out.println("Успешно вышли на маршрут");
    }

    @Override
    public void startRepair(Truck truck)  {
        truck.setStateObject(new OnRepair());
        truck.setState("states.OnRepair");
        System.out.println("Успешно отправлен в рейс");
    }


    @Override
    public void changeDriver(Truck truck) {
        if (!truck.getState().equals("OnBase")) {
            System.out.println("Смена водителя невозможна - грузовик не на базе");
            return;
        }
        boolean driverFound = false;
        for (Driver d : DriverService.getDrivers()) {
            if(d.isAvailable()) {
            truck.setFreeDriver(d);
            d.setAvailable(false);
            driverFound = true;
            break;
        }
    }

        if(driverFound) {
            FileUtil.writeDrivers(DriverService.getDrivers());
            System.out.println("Водитель успешно сменен и сохранен в файле");
        } else {
            System.out.println("Нет свободных водителей");
        }

    }

}
