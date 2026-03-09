package api.MovieTicketBooking.controllers;

import api.MovieTicketBooking.dto.BookingDto;
import api.MovieTicketBooking.services.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("bookings")
@RequiredArgsConstructor
public class BookingsController {


    private final BookingService bookingService;

    @PostMapping("/save")
    public ResponseEntity<BookingDto> createBooking(@RequestBody BookingDto bookingDto){
        return new ResponseEntity<>(bookingService.createBooking(bookingDto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{bookingId}/cancel")
    public ResponseEntity<String> cancelBooking(@PathVariable Long bookingId){
        return ResponseEntity.ok( bookingService.cancelBooking(bookingId));
    }
}
