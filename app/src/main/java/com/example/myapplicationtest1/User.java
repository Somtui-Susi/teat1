package com.example.myapplicationtest1;

public class User {
        String name;
        String email;
        String gender;
        String username;
        String password;
        String birthday;
        String createdAt;
        String updatedAt;

        void getSummary(){
                System.out.println(this.name+":"+this.email+" "+this.gender+" "+this.username+" "+this.password+" "+this.birthday+" "+this.createdAt+" "+this.updatedAt);

        }
}