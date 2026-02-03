package com.vti.frontend;

import com.vti.backend.controller.UserController;
import com.vti.backend.service.UserService;
import com.vti.backend.service.iml.UserServiceImpl;

import java.sql.SQLException;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) throws Exception {
        UserController userController = new UserController();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1) Nhập dữ liệu cho Employee/Manager/Admin");
            System.out.println("2) Lấy dữ liệu User theo Project ID.");
            System.out.println("3) Đăng nhập vào Admin.");
            System.out.println("4) Thêm mới Employee.");
            System.out.println("5) Thoát chương trình.");
            int choice = scanner.nextInt();
            switch (choice){
                case 1:
                    userController.addUser();
                    break;
                case 2:
                    userController.getUserByProjectId();
                case 3:
                    userController.login();
                case 4:
                    userController.addEmployee();
                case 5:
                    return;
            }

        }
    }

}
