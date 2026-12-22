package tech.smurl.formrelay.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class RegisterResponseDto {
    private UUID id;
    private String email;
    private String name;
    private String message;
}
