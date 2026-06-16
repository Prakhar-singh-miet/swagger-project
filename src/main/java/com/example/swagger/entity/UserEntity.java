package com.example.swagger.entity;

import jakarta.persistence.*;

@Entity
@Table(name="USERS")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
    @SequenceGenerator(name = "user_seq", sequenceName = "USER_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "age")
    private int age;

   public  UserEntity() {

    }

   public  UserEntity(String name, int age) {
        name = this.name;
        age = this.age;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setId(Long id)
    {
       this.id=id;
    }
     public void setName(String name)
     {
         this.name=name;
     }
      public void setAge(int age)
      {
          this.age=age;
      }

}
