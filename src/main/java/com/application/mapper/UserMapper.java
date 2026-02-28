package com.application.mapper;

import com.application.entities.UserEntity;
import com.example.model.AdminCreateRequest;
import com.example.model.UserCreateRequest;
import com.example.model.UserResponse;
import com.example.model.UserUpdateRequest;
import org.mapstruct.*;

import java.util.List;

import static org.mapstruct.NullValuePropertyMappingStrategy.IGNORE;

@Mapper(componentModel = "spring")
public interface UserMapper {

// User creating request

    @Mapping(source = "name",target = "name")
    @Mapping(target = "password",ignore = true)
    @Mapping(target = "role",constant = "CUSTOMER")
    @Mapping(source = "email",target = "email")
    @Mapping(source = "phoneNumber",target = "phoneNumber")
    @Mapping(source = "address",target="address")
    @Mapping(target = "createdDate",ignore = true)
    @Mapping(target = "updatedAt",ignore = true)
    UserEntity toEntity(UserCreateRequest user);

    @Mapping(source = "name",target = "name")
    @Mapping(source = "password",target = "password")
    @Mapping(target = "role",constant = "ADMIN")
    @Mapping(source = "email",target = "email")
    @Mapping(source = "phoneNumber",target = "phoneNumber")
    @Mapping(source = "address",target="address")
    @Mapping(target = "createdDate",ignore = true)
    @Mapping(target = "updatedAt",ignore = true)
    UserEntity toEntity(AdminCreateRequest admin);

    @Mapping(source = "id",target = "id")
    @Mapping(source = "name",target = "name")
    @Mapping(source = "role",target = "role")
    @Mapping(source = "email",target = "email")
    @Mapping(source = "createdDate",target = "createdDate")
    @Mapping(source = "updatedAt",target = "updatedAt")
    @Mapping(source = "phoneNumber",target = "phoneNumber")
    UserResponse toDtoUserResponse(UserEntity userEntity);
    List<UserResponse> toDtoListResponse (List<UserEntity> userEntities);

    // User Update request
    @BeanMapping(nullValuePropertyMappingStrategy = IGNORE)
    @Mapping(source = "name",target = "name")
    @Mapping(target = "password",ignore = true)
    @Mapping(source = "email",target = "email")
    @Mapping(source = "phoneNumber",target = "phoneNumber")
    UserEntity toEntityForUpdation
    (UserUpdateRequest dto,@MappingTarget UserEntity user);

}
