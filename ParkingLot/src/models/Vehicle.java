package models;

import enums.VehicleType;

public abstract class Vehicle {
    private final VehicleType vehicleType;
    private final String vehcileNumber;

    protected Vehicle(VehicleType vehicleType, String vehcileNumber) {
        this.vehicleType = vehicleType;
        this.vehcileNumber = vehcileNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getVehcileNumber() {
        return vehcileNumber;
    }
}
