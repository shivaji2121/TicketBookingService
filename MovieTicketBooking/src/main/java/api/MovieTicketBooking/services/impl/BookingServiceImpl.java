package api.MovieTicketBooking.services.impl;

import api.MovieTicketBooking.dto.BookingDto;
import api.MovieTicketBooking.entity.BookingsEntity;
import api.MovieTicketBooking.entity.Seats;
import api.MovieTicketBooking.entity.Show;
import api.MovieTicketBooking.repository.BookingRepository;
import api.MovieTicketBooking.repository.SeatsRepository;
import api.MovieTicketBooking.repository.ShowRepository;
import api.MovieTicketBooking.services.BookingService;
import api.MovieTicketBooking.util.BookingStatus;
import api.MovieTicketBooking.util.SeatStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final SeatsRepository seatsRepository;
    private final ShowRepository showRepository;
    private final BookingRepository bookingRepository;


    @Override
    @Transactional
    public BookingDto createBooking(BookingDto bookingDto) {
        Show show=showRepository.findById(bookingDto.getShowId()).orElseThrow(()->new RuntimeException("show not found"));

        List<Seats> seats = seatsRepository
                .findByShowIdAndSeatNumberIn(bookingDto.getShowId(),bookingDto.getSeatNumbers());

        List<String> seatNames=seats.stream().map(Seats::getSeatNumber).toList();

        for (Seats seats1:seats){
            if(seats1.getStatus()== SeatStatus.BOOKED){
                throw new RuntimeException("Seat already booked: " + seats1.getSeatNumber());
            }

        }
        seats.forEach(seats1 -> seats1.setStatus(SeatStatus.BOOKED));
        seatsRepository.saveAll(seats);

        BigDecimal pricePerSeat = new BigDecimal("200");
        BigDecimal totalPrice = pricePerSeat.multiply(new BigDecimal(seats.size()));

        BookingsEntity bookings=new BookingsEntity();
        bookings.setUserId(bookingDto.getUserId());
        bookings.setShow(show);
        bookings.setSeats(seats);
        bookings.setBookingStatus(BookingStatus.CONFIRMED);
        bookings.setTotalPrice(totalPrice);

        BookingsEntity saved=bookingRepository.save(bookings);


        return BookingDto.builder()
                .id(saved.getId())
                .showId(saved.getShow().getId())
                .userId(saved.getUserId())
                .seatNumbers(seatNames)
                .bookingStatus(saved.getBookingStatus())
                .totalPrice(saved.getTotalPrice())
                .createdAt(saved.getCreatedAt())
                .updatedAt(saved.getUpdatedAt())
                .build();
    }
}
