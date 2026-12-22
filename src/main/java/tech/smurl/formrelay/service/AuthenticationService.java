package tech.smurl.formrelay.service;

import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tech.smurl.formrelay.dto.LoginRequestDto;
import tech.smurl.formrelay.dto.LoginResponseDto;
import tech.smurl.formrelay.dto.RegisterRequestDto;
import tech.smurl.formrelay.dto.RegisterResponseDto;
import tech.smurl.formrelay.entity.UserEntity;
import tech.smurl.formrelay.mapper.UserMapper;
import tech.smurl.formrelay.repository.UsersRepository;

@Service
public class AuthenticationService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthenticationService(UsersRepository usersRepository,
                                 PasswordEncoder passwordEncoder,
                                 AuthenticationManager authenticationManager,
                                 JwtService jwtService){
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public RegisterResponseDto registerUser(@Valid RegisterRequestDto registerRequestDto) {
        registerRequestDto.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
        UserEntity user = UserMapper.toEntity(registerRequestDto);
        UserEntity createdUser = usersRepository.save(user);
        return UserMapper.toDto(createdUser);
    }

    public LoginResponseDto loginUser(@Valid LoginRequestDto loginRequestDto) {
        Authentication authentication =authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.getEmail(),loginRequestDto.getPassword()));

        String token =jwtService.generateJwtToken(authentication);
        LoginResponseDto loginResponseDto = LoginResponseDto.builder()
                .token(token)
                .message("Successfully logged in")
                .build();

        return loginResponseDto;
    }
}
