package utility;

import models.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyFeeStrategy implements FeeStrategy{
    private static final double RATE_PER_HOUR = 20.0;
    @Override
    public double calculateFee(Ticket ticket) {
        long mintuesParked = Duration.between(ticket.getEntryTime() , LocalDateTime.now()).toMinutes();
        double hours = Math.max(1, Math.ceil(mintuesParked/60.0));

        return  hours * RATE_PER_HOUR;
    }
}
