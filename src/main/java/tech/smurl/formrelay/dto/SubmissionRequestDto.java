package tech.smurl.formrelay.dto;

import lombok.*;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmissionRequestDto {
    private String api;
    private String subject;
    private String to;
    private String mailBody;
}
