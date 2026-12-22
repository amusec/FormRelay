package tech.smurl.formrelay.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tech.smurl.formrelay.entity.ApiKeyDetails;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ApiGetResponseDto {
    private String email;
    private String name;
    private List<ApiKeyDetails> apis;
}
