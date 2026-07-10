package dto;

import java.util.Map;

public record ParkingStatusResponse(int totalSpots, int occupiedSpots, int availableSpots, Map<Integer, Integer> occupiedPerFloor) {
}
