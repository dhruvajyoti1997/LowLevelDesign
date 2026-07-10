package controller;

import dto.ParkVehicleRequest;
import dto.ParkVehicleResponse;

@RestController
public class ParkingController {

    private final ParkingLotService parkingLotService;

    public ParkingController(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    @PostMapping("/parkVehicle")
    public ParkVehicleResponse parkVehicle(@RequestBody ParkVehicleRequest request) {
        return parkingLotService.(request);
    }

    @PostMapping("/unparkVehicle")
    public UnparkVehicleResponse unparkVehicle(@RequestBody UnparkVehicleRequest request) {
        return parkingLotService.unparkVehicle(request);
    }

    @GetMapping("/availableSlots")
    public AvailableSlotsResponse availableSlots() {
        return parkingLotService.getAvailableSlots();
    }

    @GetMapping("/ticket/{id}")
    public TicketResponse getTicket(@PathVariable("id") String id) {
        return parkingLotService.getTicket(id);
    }

    @GetMapping("/parkingStatus")
    public ParkingStatusResponse parkingStatus() {
        return parkingLotService.getParkingStatus();
    }
}