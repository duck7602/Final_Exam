package com.vti.backend.service.iml;

import com.vti.backend.repository.UserRepository;
import com.vti.backend.repository.impl.UserRepositoryImpl;
import com.vti.backend.service.UserService;
import com.vti.entity.Role;
import com.vti.entity.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository = new UserRepositoryImpl();
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void addUser() throws SQLException {
        System.out.println("Nhập vào thông tin User:");
        System.out.println("Full Name:");
        String fullName = scanner.nextLine();
        System.out.println("Email:");
        String email = scanner.nextLine();
        System.out.println("Password:");
        String password = scanner.nextLine();
        System.out.println("Exp in Year:");
        String expInput = scanner.nextLine();
        Integer expInYear = null;
        if (!expInput.trim().isEmpty() && !expInput.equalsIgnoreCase("null")) {
            expInYear = Integer.parseInt(expInput);
        }
        System.out.println("Pro Skill:");
        String proSkill = scanner.nextLine();
        if (proSkill == null
                || proSkill.trim().isEmpty()
                || proSkill.equalsIgnoreCase("null")) {
            proSkill = null;
        }
        System.out.println("Project ID:");
        int projectId = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Role (employee / manager / admin): ");
        String roleInput = scanner.nextLine();
        Role role = Role.fromValue(roleInput);
        userRepository.addUser(fullName, email, password, expInYear, proSkill, projectId, role);

    }

    @Override
    public void getUserByProjectId() {
        System.out.println("Nhập vào Project ID:");
        int projectId = scanner.nextInt();
        List<User> users = userRepository.getUserByProjectId(projectId);
        System.out.println("+-------------------------------------------------Thông tin User------------------------------" +
                "-----------------------------+");
        System.out.println("| ID    | Full Name       | Email        | Password         | Exp In Year   | Pro Skill      |" +
                "Project ID      | Role       |");
        System.out.println("+---------------------------------------------------------------------------------------------" +
                "-----------------------------+");
        for (User user : users) {
            int id = user.getId();
            String fullName = user.getFullName();
            String email = user.getEmail();
            String password = user.getPassword();
            String expInYear = (user.getexpInYear() == null) ? "NULL" : user.getexpInYear().toString();
            String proSkill = (user.getproSkil() == null) ? "NULL" : user.getproSkil();
            String role = user.getRole().getValue();
            System.out.printf("| %-5d | %-15s | %-12s | %-16s | %-13s |%-15s |%-16d|%-12s|%n",
                    id, fullName, email, password, expInYear, proSkill, projectId, role);
        }
    }

    @Override
    public void login() throws Exception {
        System.out.println("Nhập thông tin tải khoản");
        System.out.println("Email:");
        String email = scanner.nextLine();
        System.out.println("Password:");
        String password = scanner.nextLine();
        validateEmail(email);
        validatePassword(password);
        userRepository.login(email, password);
    }

    @Override
    public void addEmployee() throws Exception {
        System.out.println("Nhập vào thông tin của employee");
        System.out.println("Full Name:");
        String fullName = scanner.nextLine();
        System.out.println("Email:");
        String email = scanner.nextLine();
        validateEmail(email);
        validateFullName(fullName);
        userRepository.addEmployee(fullName, email);
    }

    public static void validateEmail(String email) throws Exception {
        if (email == null || email.isEmpty()) {
            throw new Exception("Không được để trống Email.");
        }
        String regex = "^[\\w.-]+@[\\w.-]+\\.[a-z A-Z]{2,}$";
        if (!email.matches(regex)) {
            throw new Exception("Email không đúng định dang.");
        }
    }

    public static void validatePassword(String password) throws Exception {
        if (password == null || password.isEmpty()) {
            throw new Exception("Password không được để trống.");
        }
        if (password.length() < 6 || password.length() > 12) {
            throw new Exception("Password nhập từ 6 đến 12 ký tự.");
        }
    }

    public static void validateFullName(String fullName) throws Exception {
        if (fullName == null || fullName.isEmpty()) {
            throw new Exception("Full Name không được để trống.");
        }
        String regex = "^[A-Z a-z]+$";
        if (!fullName.matches(regex)) {
            throw new Exception("Full Name chỉ chứa chữ, không chứa ký tự đặc biệt.");
        }
    }
}

