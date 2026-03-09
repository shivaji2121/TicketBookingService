package api.MovieTicketBooking.services;

import api.MovieTicketBooking.dto.ShowRequestDto;
import api.MovieTicketBooking.dto.ShowResponseDto;

public interface ShowService {
    ShowResponseDto createShows(ShowRequestDto dto);
}
