package tech.smurl.formrelay.service;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import tech.smurl.formrelay.dto.ApiGetResponseDto;
import tech.smurl.formrelay.dto.ApiRequestDto;
import tech.smurl.formrelay.dto.ApiResponseDto;
import tech.smurl.formrelay.entity.ApiKeyDetails;
import tech.smurl.formrelay.entity.UserEntity;
import tech.smurl.formrelay.repository.UsersRepository;

import java.util.List;
import java.util.UUID;

@Service
public class ApiService {
    private final UsersRepository usersRepository;

    public ApiService(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }


    @Transactional
    public ApiResponseDto createApi(@Valid ApiRequestDto apiRequestDto, String email) {
        UserEntity userEntity = usersRepository.findByEmail(email);
        ApiKeyDetails apiKeyDetails = new ApiKeyDetails();
        apiKeyDetails.setAppName(apiRequestDto.getAppName());
        String hash = UUID.randomUUID().toString();
        apiKeyDetails.setApiKeyHash(hash);
        userEntity.getApiKeys().add(apiKeyDetails);
        ApiResponseDto apiResponseDto = new ApiResponseDto();
        apiResponseDto.setApiKey(hash);
        apiResponseDto.setAppName(apiRequestDto.getAppName());
        apiResponseDto.setMessage("Created API successfully");
        return apiResponseDto;
    }

    public ApiGetResponseDto getApi(@Nullable String email) {
        UserEntity entity =  usersRepository.findByEmail(email);
        ApiGetResponseDto apiGetResponseDto = new ApiGetResponseDto();
        apiGetResponseDto.setEmail(entity.getEmail());
        apiGetResponseDto.setName(entity.getName());
        List<ApiKeyDetails> apiKeyDetailsList = entity.getApiKeys();
        apiGetResponseDto.setApis(apiKeyDetailsList);
        return apiGetResponseDto;
    }

    @Transactional
    public boolean deleteApiKey(String apiKeyHash, @Nullable String email) {
        UserEntity entity = usersRepository.findByEmail(email);

        return entity.getApiKeys().removeIf(
          key -> key.getApiKeyHash().equals(apiKeyHash)
        );

    }
}
