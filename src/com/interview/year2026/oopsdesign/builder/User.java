package com.interview.year2026.oopsdesign.builder;

public class User {

    private String name;
    private String email;
    private String city;
    private int age;

    private User(UserBuilder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
        this.city = builder.city;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", city='" + city + '\'' +
                ", age=" + age +
                '}';
    }

    public static class UserBuilder {

        private String name;
        private int age;
        private String email;
        private String city;

        public UserBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        public UserBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public UserBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public UserBuilder setCity(String city) {
            this.city = city;
            return this;
        }
        User build(){
            return new User(this);
        }
    }
}
