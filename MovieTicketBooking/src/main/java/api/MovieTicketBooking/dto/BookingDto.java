package api.MovieTicketBooking.dto;

import api.MovieTicketBooking.entity.Seats;
import api.MovieTicketBooking.util.BookingStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class BookingDto {

    private Long id;

    private Long userId;

    private Long showId;

    private List<String> seatNumbers;

    private BookingStatus bookingStatus;

    private BigDecimal totalPrice;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}