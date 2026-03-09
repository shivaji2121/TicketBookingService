package api.MovieTicketBooking.services;

import api.MovieTicketBooking.dto.TheaterDto;
import api.MovieTicketBooking.entity.Theater;
import org.springframework.stereotype.Repository;

@Repository
public interface TheaterService{
    TheaterDto saveTheater(TheaterDto theaterDto);
}
