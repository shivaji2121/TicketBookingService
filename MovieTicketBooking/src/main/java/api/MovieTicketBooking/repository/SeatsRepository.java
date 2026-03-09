package api.MovieTicketBooking.repository;

import api.MovieTicketBooking.entity.Seats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatsRepository extends JpaRepository<Seats, Long> {

  List<Seats> findByShowIdAndSeatNumberIn(Long showId, List<String> seats);
}
