package tech.smurl.formrelay.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.smurl.formrelay.entity.UserEntity;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsersRepository extends JpaRepository<UserEntity, UUID> {
    UserEntity findByEmail(String email);
    Optional<UserEntity> findByApiKeys_ApiKeyHash(String apiKeyHash);
}
