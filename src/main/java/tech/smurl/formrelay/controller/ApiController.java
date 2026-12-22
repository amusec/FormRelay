package tech.smurl.formrelay.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import tech.smurl.formrelay.dto.*;
import tech.smurl.formrelay.service.ApiService;

@RestController
@RequestMapping("/api/keys")
public class ApiController {
    private final ApiService apiService;

    public ApiController(ApiService apiService){
        this.apiService = apiService;
    }

    @PostMapping()
    public ResponseEntity<ApiResponseDto> createApi(
            @Valid @RequestBody ApiRequestDto apiRequestDto,
            @AuthenticationPrincipal Jwt jwt){
        ApiResponseDto responseDto = apiService.createApi(apiRequestDto, jwt.getSubject());
        return ResponseEntity.ok(responseDto);
    }


    @GetMapping()
    public ResponseEntity<ApiGetResponseDto> getApi(@AuthenticationPrincipal Jwt jwt){
        ApiGetResponseDto apiGetResponseDto = apiService.getApi(jwt.getSubject());
        return ResponseEntity.ok(apiGetResponseDto);
    }

    @DeleteMapping("/{apiKeyHash}")
    public ResponseEntity<Void> deleteApi(@PathVariable String apiKeyHash, @AuthenticationPrincipal Jwt jwt){
        boolean isDeleted = apiService.deleteApiKey(apiKeyHash, jwt.getSubject());
        return isDeleted?ResponseEntity.noContent().build():ResponseEntity.notFound().build();
    }


}
