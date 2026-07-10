package utility;

import enums.SpotType;
import models.ParkingFloor;
import models.ParkingSpot;
import models.Ticket;
import models.Vehicle;

import java.util.*;

public class ParkingLot {
    private static ParkingLot instance;

    private final List<ParkingFloor> parkingFloorList;

    private final Map<String, Ticket> ticketMap = new HashMap<>();
    private final List<ParkingLotObserver> observers = new ArrayList<>();
    private int ticketCounter = 0;

    private SpotAllocationStrategy allocationStrategy;
    private FeeStrategy feeStrategy;

    public ParkingLot(List<ParkingFloor> floors, SpotAllocationStrategy allocationStrategy, FeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
        this.allocationStrategy = allocationStrategy;
        this.parkingFloorList = floors;
    }

    public static synchronized ParkingLot getInstance(List<ParkingFloor> floors , SpotAllocationStrategy allocationStrategy,
                                                      FeeStrategy feeStrategy1){
        if(instance == null){
            instance = new ParkingLot(floors , allocationStrategy , feeStrategy1);
        }

        return instance;

    }

    public static ParkingLot getInstance() {
        if (instance == null) throw new IllegalStateException("ParkingLot not initialized yet");
        return instance;
    }
    public List<ParkingFloor> getFloors() { return parkingFloorList; }

    public synchronized Ticket park(Vehicle vehicle){
        ParkingSpot spot = allocationStrategy.findSpot(vehicle.getVehicleType() ,parkingFloorList)
                .orElseThrow();
        spot.occupy(vehicle);

        Ticket ticket = new Ticket((String.valueOf(++ticketCounter)), vehicle, spot);

        ticketMap.put(ticket.getTicketId(), ticket);

        if(spot.getSpotType() != null && isFull(spot.getFloorNo(), spot.getSpotType())){
            observers.forEach(i -> i.onSpotFull(spot.getFloorNo(), spot.getSpotType()));
        }

        return ticket;
    }

    public synchronized Ticket unpark(String ticketId){
        Ticket ticket = ticketMap.get(ticketId);

        double fee = feeStrategy.calculateFee(ticket);
        ticket.close(fee);
        ticket.getSpot().vacate();

        observers.forEach(i -> i.onSpotFreed(ticket.getSpot().getFloorNo() , ticket.getSpot().getSpotType()));
        return ticket;
    }

    public Map<SpotType , Long> getAvailableSpotsByType(){
        Map<SpotType, Long> spotsCount = new EnumMap<>(SpotType.class);

        for(SpotType type : SpotType.values()){
            long total =0;
            for(ParkingFloor floor : parkingFloorList){
                total = total + floor.countFreeSpots(type);
            }
            spotsCount.put(type, total);
        }

        return spotsCount;
    }

    public Ticket getTicket(String ticketId){
        return ticketMap.get(ticketId);
    }

    private boolean isFull(int floorNo, SpotType spotType) {
        for(ParkingFloor floor : parkingFloorList){
            if(floor.getFloorNumber() == floorNo){
                return floor.countFreeSpots(spotType) ==0;
            }
        }
        return false;
    }

}
