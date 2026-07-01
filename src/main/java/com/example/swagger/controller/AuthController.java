package com.example.swagger.controller;

import com.example.swagger.myclass.LoginRequest;
import com.example.swagger.myclass.LoginResponse;
import com.example.swagger.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private JwtUtil jwtUtil;

    private static final String VALID_USERNAME="admin";
    private static final String VALID_PASSWORD="admin123";
    @Operation(summary="Login",description="Validates credentials and return jwt token")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request)
    {
  if(VALID_USERNAME.equals(request.getUsername())&&
   VALID_PASSWORD.equals(request.getPassword()))
  {
      String token=jwtUtil.generateToken(request.getUsername());
      return ResponseEntity.ok(new LoginResponse(token,"loginSuceesfull"));
  }
   return ResponseEntity.status(401).body(new LoginResponse(null,"Invalid Username or password"));
    }
}
