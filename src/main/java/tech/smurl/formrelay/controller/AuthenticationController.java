package tech.smurl.formrelay.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.smurl.formrelay.dto.LoginRequestDto;
import tech.smurl.formrelay.dto.LoginResponseDto;
import tech.smurl.formrelay.dto.RegisterRequestDto;
import tech.smurl.formrelay.dto.RegisterResponseDto;
import tech.smurl.formrelay.service.AuthenticationService;

@RestController
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService){
        this.authenticationService= authenticationService;
    }


    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDto> registerRequest(@Valid @RequestBody RegisterRequestDto registerRequestDto){
        RegisterResponseDto registerResponseDto = authenticationService.registerUser(registerRequestDto);
        return ResponseEntity.ok(registerResponseDto);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> AuthenticateUser(
            @Valid @RequestBody LoginRequestDto loginRequestDto,
            @AuthenticationPrincipal Jwt jwt){
        LoginResponseDto loginResponseDto = authenticationService.loginUser(loginRequestDto);
        return ResponseEntity.ok(loginResponseDto);
    }



}
