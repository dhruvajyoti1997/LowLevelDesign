package dto;

import enums.TicketStatus;

import java.time.LocalDateTime;

public record TicketResponse(String ticketId, String licensePlate, String spotId,
                             LocalDateTime entryTime, LocalDateTime exitTime, TicketStatus status, double fee) {
}
