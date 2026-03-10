package api.MovieTicketBooking.services.impl;

import api.MovieTicketBooking.dto.UserDto;
import api.MovieTicketBooking.repository.UserRepository;
import api.MovieTicketBooking.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;


    @Override
    public List<UserDto> usersList() {

        PageRequest pageRequest =PageRequest.of(0,10, Sort.Direction.DESC,"createdAt");

        return userRepository.findAllByDeletedAtIsNull(pageRequest).stream()
                .map(user->UserDto.builder()
                                .id(user.getId())
                                .name(user.getName())
                                .lastName(user.getLastName())
                                .email(user.getEmail())
                                .mobile(user.getMobile())
                                .dateOfBirth(user.getDateOfBirth())
                                .lastLogin(user.getLastLogin())
                                .role(user.getRole())
                                .createdAt(user.getCreatedAt())
                                .updatedAt(user.getUpdatedAt())
                                .deletedAt(user.getDeletedAt())
                                .build()

                        ).toList();
    }
}
