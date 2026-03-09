package api.MovieTicketBooking.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class ShowResponseDto {
    private Long showId;
    private Long movieId;
    private String movieTitle;
    private Long theaterId;
    private BigDecimal price;
    private String theaterName;
    private List<SeatDto> seats;
}