package com.example.swagger.myclass;

public class UserResponse {
     String name;
     int age;
      String msg;

      public String getName()
      {
          return name;
      }
       public int getAge()
       {
           return age;
       }
        public String getMsg()
        {
            return msg;
        }
         public void setName(String name)
         {
              this.name=name;
         }
          public void setAge(int age)
          {
              this.age=age;
          }
           public void setMsg(String msg)
           {
               this.msg=msg;
           }
}
