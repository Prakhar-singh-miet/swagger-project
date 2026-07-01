package com.example.swagger.myclass;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank(message = "username cannot be empty")
    private String username;
    @NotBlank(message="password cannot be empty")
    private String password;
    public void setUsername(String username)
    {
        this.username=username;
    }
    public String getUsername()
    {
        return username;
    }
    public void setPassword(String password)
    {
        this.password=password;
    }
    public String getPassword()
    {
        return password;
    }
}
