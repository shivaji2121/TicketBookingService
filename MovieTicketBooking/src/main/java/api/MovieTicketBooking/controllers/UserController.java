package api.MovieTicketBooking.controllers;


import api.MovieTicketBooking.dto.UserDto;
import api.MovieTicketBooking.entity.User;
import api.MovieTicketBooking.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping(path = "/users/list")
    public ResponseEntity<List<UserDto>> usersList(@AuthenticationPrincipal User user){
        return ResponseEntity.ok(userService.usersList());
    }

}
