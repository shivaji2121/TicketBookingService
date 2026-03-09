package api.MovieTicketBooking.repository;

import api.MovieTicketBooking.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowRepository extends JpaRepository<Show,Long> {
}
