package com.example.swagger.myclass;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class UserRequest {
    @NotBlank(message="message cannot be empty")
    private String name;
      @Min(value=18,message = "age must be atleast 18")
     private  int age;

     public String getName()
     {
         return name;
     }
      public void setName(String name)
      {
          this.name=name;
      }
       public int getAge()
       {
           return age;
       }
        public void setAge(int age)
        {
            this.age=age;
        }
}
