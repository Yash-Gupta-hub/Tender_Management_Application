package com.tcs.tendermanagementapplication.dto;

public class LoginDTO {

    private String email;

    private String password;

    public LoginDTO() {
    }

    public LoginDTO(String password, String username) {
        this.password = password;
        this.email = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "LoginDTO{" +
                "email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
