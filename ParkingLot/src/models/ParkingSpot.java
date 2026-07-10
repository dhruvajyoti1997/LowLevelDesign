package models;

import enums.SpotStatus;
import enums.SpotType;

public class ParkingSpot {
    private final String spotId;
    private final int floorNo;
    private final SpotType spotType;
    private final int distanceFromEntrance;
    private volatile SpotStatus status;

    private Vehicle vehicle;


    public ParkingSpot(String spotId, int floorNo, SpotType spotType, int distanceFromEntrance) {
        this.spotId = spotId;
        this.floorNo = floorNo;
        this.spotType = spotType;
        this.distanceFromEntrance = distanceFromEntrance;
    }

    public boolean isFree(){
        return status == SpotStatus.FREE;
    }

    public void occupy(Vehicle vehicle){
        this.vehicle = vehicle;
        this.status = SpotStatus.OCCUPIED;
    }

    public void vacate(){
        this.vehicle = null;
        this.status = SpotStatus.FREE;
    }

    public String getSpotId() {
        return spotId;
    }

    public int getFloorNo() {
        return floorNo;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public int getDistanceFromEntrance() {
        return distanceFromEntrance;
    }

    public SpotStatus getStatus() {
        return status;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
