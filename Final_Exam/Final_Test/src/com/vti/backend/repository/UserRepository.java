package com.vti.backend.repository;

import com.vti.entity.Role;
import com.vti.entity.User;

import java.sql.SQLException;
import java.util.List;

public interface UserRepository {
    void addUser(String fullName, String email, String password, Integer expInYear, String proSkill, int projectId, Role role) throws SQLException;
    List<User> getUserByProjectId(int projectId);
    void login(String email, String password) throws Exception;
    void addEmployee(String fullName, String email) throws SQLException;
}
