package com.vti.backend.service;

import java.sql.SQLException;

public interface UserService {
    void addUser() throws SQLException;
    void getUserByProjectId();
    void login() throws Exception;
    void addEmployee() throws Exception;
}
