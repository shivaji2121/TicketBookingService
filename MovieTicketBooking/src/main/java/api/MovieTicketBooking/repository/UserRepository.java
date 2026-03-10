package api.MovieTicketBooking.repository;


import api.MovieTicketBooking.dto.UserDto;
import api.MovieTicketBooking.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User>  findByEmail(String email);
    Optional<User> findByEmailAndDeletedAtIsNull(String email);

    List<UserDto> findAllByDeletedAtIsNull(Pageable pageable);
}
