package api.MovieTicketBooking.services;

import api.MovieTicketBooking.dto.BookingDto;

public interface BookingService {
    BookingDto createBooking(BookingDto bookingDto);

    String cancelBooking(Long bookingId);
}
