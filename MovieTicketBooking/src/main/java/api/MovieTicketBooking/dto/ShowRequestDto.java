package api.MovieTicketBooking.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ShowRequestDto {
    private Long movieId;
    private Long theaterId;
    private BigDecimal price;
}