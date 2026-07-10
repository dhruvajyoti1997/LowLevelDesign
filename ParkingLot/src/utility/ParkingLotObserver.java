package utility;

import enums.SpotType;

public interface ParkingLotObserver {
    void onSpotFull(int floorNumber , SpotType spotType);
    void onSpotFreed(int floorNumber, SpotType spotType);
}
