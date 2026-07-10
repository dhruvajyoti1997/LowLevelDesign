package enums;

import java.util.Set;

public enum SpotType {
    BIKE , COMPACT, LARGE;

    public boolean canFit(VehicleType vehicleType){
        return switch (this){
            case BIKE -> vehicleType == VehicleType.TWO_WHEELER;
            case COMPACT -> vehicleType == VehicleType.TWO_WHEELER || vehicleType == VehicleType.CAR;
            case LARGE -> Set.of(VehicleType.TWO_WHEELER, VehicleType.CAR , VehicleType.TRUCK)
                    .contains(vehicleType);
        };
    }
}
