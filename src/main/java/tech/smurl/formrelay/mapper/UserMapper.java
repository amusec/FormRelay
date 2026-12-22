package tech.smurl.formrelay.mapper;

import tech.smurl.formrelay.dto.RegisterRequestDto;
import tech.smurl.formrelay.dto.RegisterResponseDto;
import tech.smurl.formrelay.entity.UserEntity;

public class UserMapper {

    public static RegisterResponseDto toDto(UserEntity userEntity){
        RegisterResponseDto responseDto = new RegisterResponseDto();
        responseDto.setEmail(userEntity.getEmail());
        responseDto.setId(userEntity.getId());
        responseDto.setName(userEntity.getName());
        responseDto.setMessage("Successfully Created");
        return responseDto;
    }


    public static UserEntity toEntity(RegisterRequestDto registerRequestDto){
        UserEntity userEntity = new UserEntity();
        userEntity.setEmail(registerRequestDto.getEmail());
        userEntity.setPassword(registerRequestDto.getPassword());
        userEntity.setName(registerRequestDto.getName());
        return userEntity;
    }


}
