package utility;

import enums.VehicleType;
import models.ParkingFloor;
import models.ParkingSpot;

import java.util.List;
import java.util.Optional;

public class SpotNearestAllocation implements SpotAllocationStrategy{
    @Override
    public Optional<ParkingSpot> findSpot(VehicleType vehicleType, List<ParkingFloor> parkingFloors) {

        ParkingSpot nearestSpot = null;

        for(ParkingFloor floors : parkingFloors){
            for(ParkingSpot spots : floors.getParkingSpots()){
                if(!spots.isFree()) continue;
                if(!spots.getSpotType().canFit(vehicleType)) continue;

                if(nearestSpot == null || spots.getDistanceFromEntrance() < nearestSpot.getDistanceFromEntrance()){
                    nearestSpot = spots;
                }
            }
        }
        return Optional.ofNullable(nearestSpot);
    }
}
