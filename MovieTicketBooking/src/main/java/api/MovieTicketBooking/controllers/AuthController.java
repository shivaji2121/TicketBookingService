package api.MovieTicketBooking.controllers;

import api.MovieTicketBooking.dto.SignupRequestDto;
import api.MovieTicketBooking.dto.SignupResponseDto;
import api.MovieTicketBooking.security.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("auth")
@RestController
@RequiredArgsConstructor
@Slf4j
public class AuthController {


    private final AuthService authService;

    @PostMapping(path = "/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SignupRequestDto signupRequestDto){
        return new ResponseEntity<>(authService.signup(signupRequestDto), HttpStatus.CREATED);
    }
}
