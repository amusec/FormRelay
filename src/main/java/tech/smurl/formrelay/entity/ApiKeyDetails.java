package tech.smurl.formrelay.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class ApiKeyDetails {
    @Column(name = "app_name", nullable = false)
    private String appName;
    @Column(name = "api_key_hash", nullable = false, unique = true)
    private String apiKeyHash;
}
