package com.vti.backend.controller;

import com.vti.backend.service.UserService;
import com.vti.backend.service.iml.UserServiceImpl;

import java.sql.SQLException;

public class UserController {
    UserService userService = new UserServiceImpl();

    public void addUser() throws SQLException {
        userService.addUser();
    }

    public void getUserByProjectId() {
        userService.getUserByProjectId();
    }

    public void login() throws Exception {
        userService.login();
    }

    public void addEmployee() throws Exception {
        userService.addEmployee();

    }
}
