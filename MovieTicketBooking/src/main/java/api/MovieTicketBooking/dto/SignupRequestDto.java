package api.MovieTicketBooking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequestDto {

    private String name;

    private String lastName;

    private String email;

    private String password;

    private String mobile;

    private LocalDate dateOfBirth;
}