package com.vti.backend.repository.impl;

import com.vti.backend.repository.UserRepository;
import com.vti.entity.Role;
import com.vti.entity.User;
import com.vti.utils.JdbcUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository {

    @Override
    public void addUser(String fullName, String email, String password, Integer expInYear, String proSkill, int projectId, Role role) throws SQLException {

        String sql = "INSERT INTO user (full_name, email, password, exp_in_year, pro_skill, project_id, role)" +
                " VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = JdbcUtils.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ) {
            preparedStatement.setString(1, fullName);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, password);
            preparedStatement.setObject(4, expInYear, Types.INTEGER);
            preparedStatement.setObject(5, proSkill, Types.VARCHAR);
            preparedStatement.setInt(6, projectId);
            preparedStatement.setString(7, role.getValue());
            preparedStatement.executeUpdate();
            System.out.println("Thêm User thành công.");
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi thêm user", e);
        }
    }

    @Override
    public List<User> getUserByProjectId(int projectId) {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM user WHERE project_id = ? AND (role = 'manager' OR role = 'employee')";
        try (Connection connection = JdbcUtils.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {
            preparedStatement.setInt(1, projectId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String roleStr = resultSet.getString(8);
                Role role = Role.fromValue(roleStr);
                User user = new User(resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3),
                        resultSet.getString(4), resultSet.getInt(5), resultSet.getString(6),
                        resultSet.getInt(7), role);
                users.add(user);
            }
            return users;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lấy User", e);
        }
    }

    @Override
    public void login(String email, String password) throws Exception {
        String sql = "SELECT * FROM user WHERE email = ? AND password = ? AND role = 'admin'";
        try (Connection connection = JdbcUtils.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ) {
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (!resultSet.next()) {
                System.out.println("Nhập sai tên email hoặc mật khẩu.");
            } else {
                System.out.println("Đăng nhập thành công.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi đăng nhập", e);
        }

    }

    @Override
    public void addEmployee(String fullName, String email) throws SQLException {
        String sql = "INSERT INTO user(full_name, email, password, role)" +
                "VALUES( ?, ?, '123456', 'employee')";
        try (Connection connection = JdbcUtils.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, fullName);
            preparedStatement.setString(2, email);
            int i = preparedStatement.executeUpdate();
            System.out.println("Số lượng employee được thêm: " + i);
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi khi thêm employee",e);
        }

    }
}
