package com.example.swagger.parser;

import com.example.swagger.entity.UserEntity;
import com.example.swagger.myclass.UserRequest;
import com.example.swagger.myclass.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserParser {

    public UserEntity parseRequestToEntity(UserRequest request)
    {
        if(request==null)
        {
            throw new RuntimeException("Request cannot be null");

        }
        if(request.getName()==null||request.getName().trim().isEmpty())
            throw new RuntimeException("Name cannot be empty");
         if(request.getAge()<18)
             throw new RuntimeException("Age must be atleast 18");
         UserEntity entity=new UserEntity();
             entity.setName(request.getName().trim());
             entity.setAge(request.getAge());
              return entity;
    }
     public UserResponse parseEntityToResponse(UserEntity entity)
     {
            if(entity==null)
                throw new RuntimeException("entity cannot be null");
            UserResponse response=new UserResponse();
              response.setName(entity.getName());
              response.setAge(entity.getAge());
              response.setMsg("success");
               return response;
     }
}
