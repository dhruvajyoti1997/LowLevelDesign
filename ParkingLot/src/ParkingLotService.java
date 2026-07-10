import dto.*;
import models.ParkingFloor;
import models.ParkingSpot;
import models.Ticket;
import models.Vehicle;
import utility.ParkingLot;
import utility.VehicleFactory;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ParkingLotService {
    private final ParkingLot parkingLot = ParkingLot.getInstance();

    public ParkVehicleResponse parkVehicle(ParkVehicleRequest request){
        Vehicle vehicle = VehicleFactory.create(request.vehicleType(), request.licensePlate());
        Ticket ticket = parkingLot.park(vehicle);

        return new ParkVehicleResponse(ticket.getTicketId() , ticket.getSpot().getSpotId() ,
                ticket.getSpot().getFloorNo(), ticket.getEntryTime());
    }

    public UnparkVehicleResponse unparkVehicle(UnparkVehicleRequest request){
        Ticket ticket = parkingLot.unpark(request.ticketId());

        return new UnparkVehicleResponse(ticket.getTicketId(), ticket.getFee() , ticket.getExitTime());
    }

    public AvailableSlotsResponse getAvailableSlots(){
        return  new AvailableSlotsResponse(parkingLot.getAvailableSpotsByType());
    }

    public TicketResponse getTicket(String ticketId){
        Ticket ticket = parkingLot.getTicket(ticketId);

        return new TicketResponse(ticket.getTicketId(), ticket.getVehicle().getVehcileNumber(),
                ticket.getSpot().getSpotId(), ticket.getEntryTime(), ticket.getExitTime(),ticket.getStatus()
        , ticket.getFee());


    }

    public ParkingStatusResponse getParkingStatus(){
        List<ParkingFloor>  floors = parkingLot.getFloors();
        int total = 0;
        int occupied =0;
        Map<Integer, Integer> occupiedFloors   = new LinkedHashMap<>();

        for(ParkingFloor floor : floors){
            int floorOccupied = 0;
            for(ParkingSpot spot : floor.getParkingSpots()){
                if(!spot.isFree()) floorOccupied++;


            }

            total = total + floor.getParkingSpots().size();
            occupied = occupied + floorOccupied;

            occupiedFloors.put(floor.getFloorNumber(), floorOccupied);
        }
        return new ParkingStatusResponse(total, occupied, total - occupied, occupiedFloors);
    }



}
