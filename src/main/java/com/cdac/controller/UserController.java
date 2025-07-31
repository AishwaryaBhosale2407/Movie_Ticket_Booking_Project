package com.cdac.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cdac.dto.ApiResponse;

import com.cdac.dto.UserReqDto;
import com.cdac.dto.UserRespDto;
import com.cdac.entity.User;
import com.cdac.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;
    
    @GetMapping
    public ResponseEntity<?> listAllUsers() {
        System.out.println("in list all users");
        List<UserRespDto> users = userService.getAllUsers();
        
        if (users.isEmpty())
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        
        return ResponseEntity.ok(users);
    }


    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            return ResponseEntity.badRequest().body("Name is required");
        }
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body("Email is required");
        }
        userService.addNewUser(user);
        return ResponseEntity.ok("User added successfully");
    }
    
    @GetMapping("/{userId}")
    @Operation(description = "Get user details by ID")
    public ResponseEntity<?> getUserDetailsById(
            @PathVariable @Min(1) @Max(10000) Long userId) {
        System.out.println("in get user details " + userId);

        return ResponseEntity.ok(userService.getUserById(userId));
    }
    
    @PutMapping("/update/{userId}")
    @Operation(summary = "Update user by ID", description = "Updates the details of a user by their ID")
    public ResponseEntity<UserRespDto> updateUser(
            @PathVariable Long userId,
            @RequestBody @Valid UserReqDto userDto) {
        
        UserRespDto updatedUser = userService.updateUserById(userId, userDto);
        
        return ResponseEntity.ok(updatedUser);
    }
    
    @DeleteMapping("/delete/{userId}") 
	public ResponseEntity<?> deleteDetails
	(@PathVariable  Long userId) {
		System.out.println("in delete " + userId);
		return ResponseEntity
				.ok(userService.deleteUserById(userId));
	}


}

