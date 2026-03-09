package api.MovieTicketBooking.dto;

import api.MovieTicketBooking.util.SeatStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SeatDto {
    private String seatNumber;
    private SeatStatus status;
}