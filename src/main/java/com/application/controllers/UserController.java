package com.application.controllers;


import com.application.services.UserService;


import com.example.api.UserApi;
import com.example.model.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@Validated
public class UserController implements UserApi {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Override
    public ResponseEntity<UserResponse> createUser
            (UserCreateRequest userCreateRequest) {

            return ResponseEntity.status(HttpStatus.CREATED).body(
                    userService.createUser(userCreateRequest));
    }

    @Override
    public ResponseEntity<UserResponse> getUserById (Integer id) {
        UserResponse user = userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(user);
    }

    @Override
    public ResponseEntity<UserResponse> getUserByEmail(String email) {

        UserResponse user = userService.getUserByEmail(email);
        return ResponseEntity.status(HttpStatus.FOUND).body(user);
    }

    @Override
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> list = userService.getAllUsers();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @Override
    public ResponseEntity<UserResponse> updateUserById
            (Integer id, UserUpdateRequest userUpdateRequest){

        UserResponse response = userService.updateUserById(id,userUpdateRequest);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Override
    public ResponseEntity<String> toUpdatePassword(Integer id, ToUpdatePasswordRequest toUpdatePasswordRequest) {

       String res = userService.toUpdatePassword(id,toUpdatePasswordRequest);
       if(res != null && res != "" && res.contains("User Password Updated Succesfully"))
           return ResponseEntity.status(HttpStatus.OK).body(res);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
    }

    @Override
    public ResponseEntity<Void> deleteUserById(Integer id) {
        String res = userService.deleteUserById(id);
        if (res.contains("Deleted User By Id") && res != null && res != "") {
            return ResponseEntity.status(HttpStatus.OK).build();
        }
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

}
