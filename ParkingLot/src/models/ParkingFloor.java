package models;

import enums.SpotType;

import java.util.List;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSpot>parkingSpots;


    public ParkingFloor(int floorNumber, List<ParkingSpot> parkingSpots) {
        this.floorNumber = floorNumber;
        this.parkingSpots = parkingSpots;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public long countFreeSpots(SpotType type){
        long count =0;
        for(ParkingSpot spot : parkingSpots){
            if(spot.getSpotType() == type && spot.isFree()){
                count++;
            }
        }

        return count;
    }
}
