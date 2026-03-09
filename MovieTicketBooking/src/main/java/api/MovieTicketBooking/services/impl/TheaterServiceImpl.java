package api.MovieTicketBooking.services.impl;

import api.MovieTicketBooking.dto.TheaterDto;
import api.MovieTicketBooking.entity.Theater;
import api.MovieTicketBooking.repository.TheaterRepository;
import api.MovieTicketBooking.services.TheaterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TheaterServiceImpl implements TheaterService{


    private final TheaterRepository theaterRepository;

    @Override
    public TheaterDto saveTheater(TheaterDto theaterDto) {
        Theater  theater=toEntity(theaterDto);
        return  toDto(theaterRepository.save(theater));

    }

    private Theater toEntity(TheaterDto theaterDto){
        return Theater.builder()
                .theaterName(theaterDto.getTheaterName())
                .capacity(theaterDto.getCapacity())
                .build();
    }
    private TheaterDto toDto(Theater theater){
        return TheaterDto.builder()
                .id(theater.getId())
                .theaterName(theater.getTheaterName())
                .capacity(theater.getCapacity())
                .createdAt(theater.getCreatedAt())
                .updatedAt(theater.getUpdatedAt())
                .build();
    }

}

