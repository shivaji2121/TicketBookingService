package api.MovieTicketBooking.services.impl;

import api.MovieTicketBooking.dto.SeatDto;
import api.MovieTicketBooking.dto.ShowRequestDto;
import api.MovieTicketBooking.dto.ShowResponseDto;
import api.MovieTicketBooking.entity.Movie;
import api.MovieTicketBooking.entity.Seats;
import api.MovieTicketBooking.entity.Show;
import api.MovieTicketBooking.entity.Theater;
import api.MovieTicketBooking.repository.MovieRepository;
import api.MovieTicketBooking.repository.SeatsRepository;
import api.MovieTicketBooking.repository.ShowRepository;
import api.MovieTicketBooking.repository.TheaterRepository;
import api.MovieTicketBooking.services.ShowService;
import api.MovieTicketBooking.util.SeatStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShowServiceImpl implements ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final TheaterRepository theaterRepository;
    private final SeatsRepository seatsRepository;

    @Override
    @Transactional
    public ShowResponseDto createShows(ShowRequestDto dto) {
        Movie movie = movieRepository.findById(dto.getMovieId()).orElseThrow(()->new RuntimeException("movie not found"));
        Theater theater=theaterRepository.findById(dto.getTheaterId()).orElseThrow(()->new RuntimeException("theater not found"));

        Show show=new Show();
        show.setMovie(movie);
        show.setTheater(theater);
        show.setPrice(dto.getPrice());
        Show savedShow = showRepository.save(show);
        List<Seats> generatedSeats = generateSeats(savedShow, theater.getCapacity());

        List<SeatDto> seatDtos = generatedSeats.stream()
                .map(seat -> SeatDto.builder()
                        .seatNumber(seat.getSeatNumber())
                        .status(seat.getStatus())
                        .build())
                .toList();

        return  ShowResponseDto.builder()
                .showId(savedShow.getId())
                .movieId(savedShow.getMovie().getId())
                .movieTitle(savedShow.getMovie().getTitle())
                .theaterId(savedShow.getTheater().getId())
                .theaterName(savedShow.getTheater().getTheaterName())
                .seats(seatDtos)
                .price(savedShow.getPrice())
                .build();
    }

    @Override
    public ShowResponseDto availableSeats(Long showId) {
        Show savedShow =showRepository.findById(showId).orElseThrow(()->new RuntimeException("Show not found with id"));

        List<SeatDto> showList=seatsRepository.findAll().stream()
                .filter(seats->seats.getShow().getId().equals(showId) && seats.getStatus()==SeatStatus.AVAILABLE)
                .map(seat-> SeatDto.builder()
                        .seatNumber(seat.getSeatNumber())
                        .status(seat.getStatus())
                        .build())
                .toList();

        return ShowResponseDto.builder()
                .showId(savedShow.getId())
                .movieId(savedShow.getMovie().getId())
                .movieTitle(savedShow.getMovie().getTitle())
                .theaterId(savedShow.getTheater().getId())
                .theaterName(savedShow.getTheater().getTheaterName())
                .seats(showList)
                .price(savedShow.getPrice())
                .build();
    }

    @Override
    public Map<SeatStatus, List<String>> categoriesWiseSeats(Long showId) {
        return  seatsRepository.findAll().stream().filter(seats -> seats.getShow().getId().equals(showId))
                .collect(Collectors.groupingBy(
                        Seats::getStatus,
                        Collectors.mapping(Seats::getSeatNumber,Collectors.toList())
                ));
    };

    private List<Seats> generateSeats(Show show, int capacity) {
        int cols = 10; // seats per row
        int rows = (int) Math.ceil((double) capacity / cols);

        List<Seats> seats = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            char rowLabel = (char) ('A' + i);
            for (int j = 1; j <= cols; j++) {
                int seatNumber = i * cols + j;
                if (seatNumber > capacity) break;

                Seats seat = new Seats();
                seat.setSeatNumber(rowLabel + String.valueOf(j));
                seat.setStatus(SeatStatus.AVAILABLE);
                seat.setShow(show);

                seats.add(seat);
            }
        }

        return seatsRepository.saveAll(seats);
    }
}
