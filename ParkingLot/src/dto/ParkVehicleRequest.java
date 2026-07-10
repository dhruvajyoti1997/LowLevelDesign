package dto;

import enums.VehicleType;

public record ParkVehicleRequest(String licensePlate, VehicleType vehicleType) {
}
