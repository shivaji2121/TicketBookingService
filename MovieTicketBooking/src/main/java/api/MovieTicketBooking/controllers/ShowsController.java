package api.MovieTicketBooking.controllers;

import api.MovieTicketBooking.dto.ShowRequestDto;
import api.MovieTicketBooking.dto.ShowResponseDto;
import api.MovieTicketBooking.services.ShowService;
import api.MovieTicketBooking.util.SeatStatus;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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

    @GetMapping(path = "/{showId}/available/seats")
    public ResponseEntity<ShowResponseDto> availableSeats(@PathVariable Long showId){
        return ResponseEntity.ok(showService.availableSeats(showId));
    }

    @GetMapping(path = "/{showId}/booking/status")
    public ResponseEntity<Map<SeatStatus, List<String>>> categoriesWiseSeats(@PathVariable Long showId){
        return ResponseEntity.ok(showService.categoriesWiseSeats(showId));
    }

}
