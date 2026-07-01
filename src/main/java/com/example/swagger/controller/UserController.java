package com.example.swagger.controller;

import com.example.swagger.myclass.UserRequest;
import com.example.swagger.myclass.UserResponse;
import com.example.swagger.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@Tag(name="User Management",description = "CRUD operation for Users")
public class UserController {
    @Autowired
    UserService userService;
    @Operation(summary="create  new user",description="Validates request body and saved to Oracle db")
    @PostMapping("/save")
    public ResponseEntity<UserResponse> saveUser(@Valid @RequestBody UserRequest request)
    {
       UserResponse response= userService.saveUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @Operation(summary="get all users",description="Fetch all users from oracle db")
    @GetMapping("/all")
     public ResponseEntity<List<UserResponse>> getAllUsers()
    {
        List<UserResponse> users=userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    @Operation(summary="Get User by Id",description ="Fetches a single User by Id")
     @GetMapping("/{id}")
     public ResponseEntity<UserResponse> getUserById(@PathVariable Long id)
     {
         UserResponse userResponse=userService.getUserById(id);
          return ResponseEntity.ok(userResponse);
     }
     @Operation(summary="Update User",description ="Updates existing User by Id")
     @PutMapping("/{id}")
  public ResponseEntity<UserResponse> updateUser(@PathVariable Long id,@Valid @RequestBody UserRequest request)
  {
      UserResponse userResponse=userService.updateUser(id,request);
       return ResponseEntity.ok(userResponse);
  }
  @Operation(summary="Delete User",description = "delete user by id")
   @DeleteMapping("/{id}")
  public ResponseEntity<UserResponse> deleteUser(@PathVariable Long id)
  {
       UserResponse userResponse= userService.deleteUser(id);
        return ResponseEntity.ok(userResponse);
  }


}
