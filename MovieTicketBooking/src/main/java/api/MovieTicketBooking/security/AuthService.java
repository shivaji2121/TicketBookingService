package api.MovieTicketBooking.security;



import api.MovieTicketBooking.dto.LoginRequestDto;
import api.MovieTicketBooking.dto.LoginResponseDto;
import api.MovieTicketBooking.dto.SignupRequestDto;
import api.MovieTicketBooking.dto.SignupResponseDto;
import api.MovieTicketBooking.entity.User;
import api.MovieTicketBooking.repository.UserRepository;
import api.MovieTicketBooking.util.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getEmail(),loginRequestDto.getPassword())
        );

        User user= (User) authentication.getPrincipal();

        String token=authUtil.generateAccessToken(user);

        return new LoginResponseDto(token,user.getId());
    };

    public SignupResponseDto signup(SignupRequestDto signupRequestDto) {

        if(userRepository.findByEmailAndDeletedAtIsNull(signupRequestDto.getEmail()).isPresent()){
            throw  new RuntimeException("User already exist");
        }

        User user=User.builder()
                .name(signupRequestDto.getName())
                .email(signupRequestDto.getEmail())
                .roles(Roles.CUSTOMER)
                .dateOfBirth(signupRequestDto.getDateOfBirth())
                .lastName(signupRequestDto.getLastName())
                .mobile(signupRequestDto.getMobile())
                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .build();

        User saveUser=userRepository.save(user);
        String token=authUtil.generateAccessToken(saveUser);

        return  SignupResponseDto.builder()
                .id(saveUser.getId())
                .name(saveUser.getName())
                .email(saveUser.getEmail())
                .lastName(saveUser.getLastName())
                .mobile(saveUser.getMobile())
                .role(saveUser.getRoles())
                .createdAt(saveUser.getCreatedAt())
                .updatedAt(saveUser.getUpdatedAt())
                .deletedAt(saveUser.getDeletedAt())
                .message("User created successfully")
                .access_token(token)
                .build();
    }

}
