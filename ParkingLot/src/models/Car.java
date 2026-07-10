package models;

import enums.VehicleType;

public class Car extends Vehicle{
    public Car(String licensePlate){
        super(VehicleType.CAR , licensePlate);

    }
}
