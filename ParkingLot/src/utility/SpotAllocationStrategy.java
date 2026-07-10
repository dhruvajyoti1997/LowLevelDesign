package utility;

import enums.VehicleType;
import models.ParkingFloor;
import models.ParkingSpot;

import java.util.List;
import java.util.Optional;

public interface SpotAllocationStrategy {
    Optional<ParkingSpot> findSpot(VehicleType vehicleType, List<ParkingFloor> parkingFloors);
}
