package api.MovieTicketBooking.repository;

import api.MovieTicketBooking.dto.BookingDto;
import api.MovieTicketBooking.entity.BookingsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<BookingsEntity,Long> {
}
