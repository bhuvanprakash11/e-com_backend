package com.ecom.app.controller;


import com.ecom.app.dto.UserRequest;
import com.ecom.app.dto.UserResponse;
import com.ecom.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;

    @GetMapping("/api/Users")
    public ResponseEntity<List<UserResponse>> getAllUser(){

        return ResponseEntity.ok(userService.fetchAllUser());
    }

    @GetMapping("/api/Users/{id}")
    public ResponseEntity<UserResponse> getAllUser(@PathVariable Long id){
        return userService.fetchUserById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/api/new/Users")
    public ResponseEntity<String> getAllUser(@RequestBody UserRequest userRequest){
        userService.addUser(userRequest);

        return ResponseEntity.ok("user added");
    }

    @PutMapping("/api/update/user/{id}")
    public boolean updateUser(@PathVariable Long id , @RequestBody UserRequest userRequest){
        return userService.updateUser(id,userRequest);

    }

}
