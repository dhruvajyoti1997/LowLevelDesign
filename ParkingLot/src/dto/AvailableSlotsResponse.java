package dto;

import enums.SpotType;

import java.util.Map;

public record AvailableSlotsResponse(Map<SpotType, Long> availableByType ) {
}
