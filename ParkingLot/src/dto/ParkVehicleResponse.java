package dto;

import java.time.LocalDateTime;

public record ParkVehicleResponse(String ticketId, String spotId, int floorNumber, LocalDateTime entryTime) {
}
