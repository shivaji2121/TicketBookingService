package api.MovieTicketBooking.services;

import api.MovieTicketBooking.dto.BookingDto;

public interface BookingService {
    BookingDto createBooking(BookingDto bookingDto);
}
