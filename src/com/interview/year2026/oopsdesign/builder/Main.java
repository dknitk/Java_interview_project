package com.interview.year2026.oopsdesign.builder;

public class Main {
    public static void main(String[] args) {
        System.out.println("Builder Pattern Testing");

        LoginService loginService = new LoginService();
        loginService.registerUser("Dhamrnedra", 40, "Test@gmail.com", "Kanpur");
    }
}
