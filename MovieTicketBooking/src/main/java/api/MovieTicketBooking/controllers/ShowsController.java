package api.MovieTicketBooking.controllers;

import api.MovieTicketBooking.dto.ShowRequestDto;
import api.MovieTicketBooking.dto.ShowResponseDto;
import api.MovieTicketBooking.entity.BookingsEntity;
import api.MovieTicketBooking.services.ShowService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Data
@RequestMapping("shows")
@RestController
@RequiredArgsConstructor
public class ShowsController {

    private final ShowService showService;

    @PostMapping("/save")
    public ResponseEntity<ShowResponseDto> createShows(@RequestBody ShowRequestDto dto){
        return ResponseEntity.ok(showService.createShows(dto));
    }

}
