package api.MovieTicketBooking.services.impl;

import api.MovieTicketBooking.dto.MovieDto;
import api.MovieTicketBooking.entity.Movie;
import api.MovieTicketBooking.repository.MovieRepository;
import api.MovieTicketBooking.services.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    @Override
    public MovieDto saveMovie(MovieDto movieDto) {
        Movie movie=toEntity(movieDto);
        Movie savedMovie=movieRepository.save(movie);
        return toDto(savedMovie);
    }

    private Movie toEntity(MovieDto movieDto){
        return Movie.builder()
                .title(movieDto.getTitle())
                .description(movieDto.getDescription())
                .durationMinutes(movieDto.getDurationMinutes())
                .build();
    }

    private MovieDto toDto(Movie movie){
        return MovieDto.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .description(movie.getDescription())
                .durationMinutes(movie.getDurationMinutes())
                .createdAt(movie.getCreatedAt())
                .updatedAt(movie.getUpdatedAt())
                .build();
    }

}
