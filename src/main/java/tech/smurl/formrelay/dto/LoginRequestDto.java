package tech.smurl.formrelay.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class LoginRequestDto {
    private String email;
    private String password;
}
