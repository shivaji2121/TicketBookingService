package api.MovieTicketBooking.controllers;

import api.MovieTicketBooking.dto.MovieDto;
import api.MovieTicketBooking.services.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("movie")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;

    @PostMapping("/save")
    public ResponseEntity<MovieDto> saveMovie(@RequestBody MovieDto movieDto){
        return new ResponseEntity<>(movieService.saveMovie(movieDto), HttpStatus.CREATED);
    }
}
