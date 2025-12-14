package com.tcs.tendermanagementapplication.model;

import jakarta.persistence.*;

@Entity
 public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "USERID")
    private Integer userId;

    @Column(name = "USERNAME")
    private String userName;

    private String comapnyName;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "PASSWORD")
    private String password;

    @ManyToOne
    @JoinColumn( name = "userroleid", referencedColumnName = "ROLEID")
    private RoleModel role;

    public UserModel() { }

    public UserModel(Integer userId, String userName, String password, RoleModel roleModels) {
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.role = roleModels;
    }

    public UserModel(String userName,String comapnyName, String email, String password, RoleModel roleModels) {
        this.comapnyName = comapnyName;
        this.email = email;
        this.password = password;
        this.role = roleModels;
        this.userName = userName;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public RoleModel getRoles() {
        return role;
    }

    public void setRoles(RoleModel roleModels) {
        this.role = roleModels;
    }

    public String getComapnyName() {
        return comapnyName;
    }

    public void setComapnyName(String comapnyName) {
        this.comapnyName = comapnyName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
 
}
