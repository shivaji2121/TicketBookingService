package api.MovieTicketBooking.controllers;

import api.MovieTicketBooking.dto.MovieDto;
import api.MovieTicketBooking.dto.TheaterDto;
import api.MovieTicketBooking.entity.Theater;
import api.MovieTicketBooking.repository.MovieRepository;
import api.MovieTicketBooking.services.MovieService;
import api.MovieTicketBooking.services.TheaterService;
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
