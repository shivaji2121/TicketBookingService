package api.MovieTicketBooking.services;


import api.MovieTicketBooking.dto.UserDto;
import api.MovieTicketBooking.entity.User;

import java.util.List;

public interface UserService {
    List<UserDto> usersList();
}
