package utility;

import enums.SpotType;

public class DisplayBoardObserver implements ParkingLotObserver{
    @Override
    public void onSpotFull(int floorNumber, SpotType spotType) {
        System.out.printf("[DisplayBoard] Floor %d is FULL for %s spots%n", floorNumber, spotType);
    }

    @Override
    public void onSpotFreed(int floorNumber, SpotType spotType) {
        System.out.printf("[DisplayBoard] A %s spot freed up on floor %d%n", spotType, floorNumber);
    }
}
