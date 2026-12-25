package com.interview.year2026.oopsdesign.builder;

public class LoginService {

    void registerUser(String name, int age, String email, String city){

        User user = new User.UserBuilder()
                .setName("Dharmendra")
                .setAge(40)
                .setEmail("test@gmail.com")
                .setCity("kanpur")
                .build();

        System.out.println("User Registered Successfully --> "+ user);
    }
}
