package com.example.swagger.controller;

import com.example.swagger.myclass.UserRequest;
import com.example.swagger.myclass.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")

public class TestController {
     @GetMapping("/hello")
     public String getHello()
     {
         return "hello swagger";
     }
      @PostMapping("/user")
     public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request)
      {
          UserResponse userResponse=new UserResponse();
            userResponse.setName(request.getName());
              userResponse.setAge(request.getAge());
               userResponse.setMsg("user created successfully");
                return ResponseEntity.ok(userResponse);
      }

}
