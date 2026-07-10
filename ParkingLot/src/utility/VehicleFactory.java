package utility;

import enums.VehicleType;
import models.Car;
import models.Truck;
import models.TwoWheeler;
import models.Vehicle;

public class VehicleFactory {

    public static Vehicle create(VehicleType vehicleType , String numberPlate){
        return switch (vehicleType){
            case TWO_WHEELER -> new TwoWheeler(numberPlate);
            case CAR -> new Car(numberPlate);
            case TRUCK -> new Truck(numberPlate);
        };
    }
}
