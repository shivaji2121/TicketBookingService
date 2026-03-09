package api.MovieTicketBooking.services.impl;

import api.MovieTicketBooking.entity.Seats;
import api.MovieTicketBooking.entity.Show;
import api.MovieTicketBooking.repository.SeatsRepository;
import api.MovieTicketBooking.services.SeatService;
import api.MovieTicketBooking.util.SeatStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatServiceImpl implements SeatService {

    private final SeatsRepository seatRepository;


}
