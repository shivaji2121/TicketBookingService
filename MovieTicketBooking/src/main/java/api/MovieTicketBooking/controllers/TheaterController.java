package api.MovieTicketBooking.controllers;

import api.MovieTicketBooking.dto.BookingDto;
import api.MovieTicketBooking.dto.TheaterDto;
import api.MovieTicketBooking.entity.Theater;
import api.MovieTicketBooking.services.BookingService;
import api.MovieTicketBooking.services.TheaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("theater")
@RequiredArgsConstructor
public class TheaterController {

    private final TheaterService theaterService;

    @PostMapping("/save")
    public ResponseEntity<TheaterDto> saveTheater(@RequestBody TheaterDto theaterDto){
        return new ResponseEntity<>(theaterService.saveTheater(theaterDto), HttpStatus.CREATED);
    }
}
