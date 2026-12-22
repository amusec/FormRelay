package tech.smurl.formrelay.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class LoginResponseDto {
    private String token;
    private String message;
}
