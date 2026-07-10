package models;

import enums.VehicleType;

public class TwoWheeler extends Vehicle{
    public TwoWheeler(String vehicleNumber) {
        super(VehicleType.TWO_WHEELER, vehicleNumber);
    }
}
