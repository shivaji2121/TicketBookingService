package api.MovieTicketBooking.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ShowRequestDto {
    private Long movieId;
    private Long theaterId;
}