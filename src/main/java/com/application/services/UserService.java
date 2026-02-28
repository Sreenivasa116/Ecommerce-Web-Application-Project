package com.application.services;


import com.application.entities.UserEntity;

import com.application.exception.*;
import com.application.mapper.UserMapper;
import com.application.repositories.UserRespository;
import com.example.model.*;


import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



import java.util.*;

@Service
public class UserService {


    private final UserMapper userMapper;
    private final UserRespository userRespository;
    private final PasswordEncoder passwordEncoder;
    public UserService
            ( UserMapper userMapper, UserRespository userRespository,
              PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.userRespository = userRespository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse createUser(UserCreateRequest request){

        try {
            UserEntity userEntity = userMapper.toEntity(request);
            userEntity.setPassword(passwordEncoder.encode(request.getPassword()));
            return userMapper.toDtoUserResponse(userRespository.save(userEntity));
        }catch (DataIntegrityViolationException ex){
            throw new UserCreationFailedException("Email already exists : "+"'"+request.getEmail()+"'.");
        }
    }

    public  UserResponse getUserById(Integer id){
         UserEntity entity = userRespository.findById(id).
                 orElseThrow(() -> {throw  new UserNotFoundException("user not found by id : "+id);});
         UserResponse user = userMapper.toDtoUserResponse(entity);
         return  user;
    }

    public UserResponse getUserByEmail(String email){
        UserEntity userEntity = userRespository.findByEmail(email).orElseThrow(
                ()->  new UserNotFoundException("No user by email id "+email));
        return userMapper.toDtoUserResponse(userEntity);
    }

    public List<UserResponse> getAllUsers(){

        List<UserResponse> list = userMapper.toDtoListResponse(userRespository.findAll());
        if(list == null || list.isEmpty())
            throw new UserNotFoundException("No Users Found In DataBase ");
       return list;
    }

    public UserResponse updateUserById
            (Integer id, UserUpdateRequest dto){

        UserEntity userEntity = userRespository.findById(id).
                orElseThrow(()-> {throw new UserNotFoundException
                        ("No user found by user contact Admin for support");});
        try{
            userEntity = userMapper.toEntityForUpdation(dto,userEntity);
            if(dto.getPassword() != null && !dto.getPassword().isEmpty())
                userEntity.setPassword(passwordEncoder.encode(dto.getPassword()));
        } catch (RuntimeException e){
            throw new UserUpdateFailedException("User Updation Failed.");}

        userEntity = userRespository.save(userEntity);
        return userMapper.toDtoUserResponse(userEntity);
    }

    public String toUpdatePassword(Integer id, ToUpdatePasswordRequest dto){

        UserEntity userEntity = userRespository.findById(id)
                .orElseThrow(()->{throw new UserNotFoundException("No User Found By ID: "+id);});


        if (!passwordEncoder.matches(dto.getOldPassword(), userEntity.getPassword())) {
            throw new InvalidPasswordException("Old password is incorrect");
        }


        if (passwordEncoder.matches(dto.getNewPassword(), userEntity.getPassword())) {
            throw new InvalidPasswordException("New password cannot be the same as old password");
        }

        userEntity.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        userRespository.save(userEntity);
        return "User Password Updated Succesfully";

    }

    public String deleteUserById(Integer id){

        if(!userRespository.existsById(id))
            throw new UserNotFoundException("User does not exist by id : "+id);
        else
            userRespository.deleteById(id);
            return "Deleted User By Id: "+id;
    }


    // ADMIN SERVICES

    public UserResponse createAdmin( AdminCreateRequest adminCreateRequest){
        try {
            UserEntity userEntity = userMapper.toEntity(adminCreateRequest);
            userEntity  = userRespository.save(userEntity);
            UserResponse userResponse = userMapper.toDtoUserResponse(userEntity);
            return userResponse;

        } catch (Exception e) {
            throw new UserCreationFailedException("Admin Creation Failed");
        }
    }

}
