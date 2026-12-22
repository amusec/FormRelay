package tech.smurl.formrelay.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @ElementCollection
    @CollectionTable(
            name = "api_keys",
            joinColumns = @JoinColumn(name = "users_id")
    )
    private List<ApiKeyDetails> apiKeys = new ArrayList<>();





}
