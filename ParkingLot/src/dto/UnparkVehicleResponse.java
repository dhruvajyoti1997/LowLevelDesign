package dto;

import java.time.LocalDateTime;

public record UnparkVehicleResponse(String ticketId, double fee , LocalDateTime exitTime) {
}
