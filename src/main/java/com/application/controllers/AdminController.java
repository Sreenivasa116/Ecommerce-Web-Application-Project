package com.application.controllers;

import com.application.services.UserService;
import com.example.api.AdminApi;
import com.example.model.AdminCreateRequest;
import com.example.model.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController implements AdminApi {


    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @Override
    public ResponseEntity<UserResponse> createAdmin(AdminCreateRequest adminCreateRequest) {


        UserResponse response = userService.createAdmin(adminCreateRequest);
        if(response != null)
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

}
