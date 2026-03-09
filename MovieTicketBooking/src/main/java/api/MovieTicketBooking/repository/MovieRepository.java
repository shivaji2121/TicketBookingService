package api.MovieTicketBooking.repository;

import api.MovieTicketBooking.dto.MovieDto;
import api.MovieTicketBooking.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie,Long> {

}
