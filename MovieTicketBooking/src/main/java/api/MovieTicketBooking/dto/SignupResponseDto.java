package api.MovieTicketBooking.dto;

import api.MovieTicketBooking.util.Roles;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SignupResponseDto {

    private Long id;

    private String name;

    private String lastName;

    private String email;

    private String mobile;

    private Roles role;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime deletedAt;

    private String message;

    private String access_token;
}