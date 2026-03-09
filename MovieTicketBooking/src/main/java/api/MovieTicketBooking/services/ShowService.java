package api.MovieTicketBooking.services;

import api.MovieTicketBooking.dto.ShowRequestDto;
import api.MovieTicketBooking.dto.ShowResponseDto;
import api.MovieTicketBooking.util.SeatStatus;

import java.util.List;
import java.util.Map;

public interface ShowService {
    ShowResponseDto createShows(ShowRequestDto dto);

    ShowResponseDto availableSeats(Long showId);

    Map<SeatStatus, List<String>> categoriesWiseSeats(Long showId);
}
