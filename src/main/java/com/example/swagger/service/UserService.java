package com.example.swagger.service;

import com.example.swagger.entity.UserEntity;
import com.example.swagger.exception.ResourceNotFoundException;
import com.example.swagger.myclass.UserRequest;
import com.example.swagger.myclass.UserResponse;
import com.example.swagger.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.authentication.UserServiceBeanDefinitionParser;
import org.springframework.stereotype.Service;
import com.example.swagger.parser.UserParser;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserParser userParser;
    public UserResponse saveUser(UserRequest request)
    {
        UserEntity entity=userParser.parseRequestToEntity(request);
        UserEntity saved=userRepository.save(entity);
         return  userParser.parseEntityToResponse(saved);
    }
     public List<UserResponse> getAllUsers()
     {
         List<UserEntity> entities=userRepository.findAll();
         return entities.stream()
                 .map(entity->userParser.parseEntityToResponse(entity))
                 .collect(Collectors.toList());
     }
      public UserResponse getUserById(Long id)
      {
          UserEntity entity=userRepository.findById(id)
                  .orElseThrow(()->new ResourceNotFoundException("User not found with id"+id));
             return userParser.parseEntityToResponse(entity);

      }
  public UserResponse updateUser(Long id,UserRequest request)
  {
 UserEntity existing=userRepository.findById(id)
         .orElseThrow(()->new ResourceNotFoundException("User not Found with id"+id));
     UserEntity updated=userParser.parseRequestToEntity(request);
         updated.setId(existing.getId());

           return userParser.parseEntityToResponse(userRepository.save(updated));


  }
    public UserResponse deleteUser(Long id)
    {
         UserEntity entity=userRepository.findById(id)
                 .orElseThrow(()->new ResourceNotFoundException("user not found with id"+id));
          userRepository.deleteById(id);
            UserResponse userResponse=userParser.parseEntityToResponse(entity);
            userResponse.setMsg("User deleted Successfully");
            return userResponse;

    }

}
