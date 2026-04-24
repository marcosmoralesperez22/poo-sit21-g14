package Controlers;

import Models.User;

public class UserManager {
    private static User loggedInUser;
    private static UserList userList;


    public UserManager() {
        this.userList = new UserList();


    }

    public static void createUser(String userName, int userAge, int userPhone, String userPassword) {
        assert userName != null : "UserName should not be null";
        assert userAge > 0 : "UserAge should be greater than 0";
        assert userPhone > 0 : "UserPhone should be greater than 0";
        assert userPassword != null : "UserPassword should not be null";

        try {
            UserNode newUser = new UserNode(userName, userAge, userPhone, userPassword);
            if (checkName(userName) && checkPhone(userPhone) && checkAge(userAge) && checkPassword(userPassword)) {
                userList.addUser(newUser);
                System.out.println("Usuario creado exitosamente");
            }
        } catch (Exception e) {
            System.err.println("Exception in createUser: " + e.getMessage());
        }
    }

    private static boolean checkName(String userName) {
        assert userName != null : "UserName should not be null";
        try {
            return userName.matches("[a-zA-Z]+");
        } catch (Exception e) {
            System.err.println("Exception in checkName: " + e.getMessage());
            return false;
        }
    }

    private static boolean checkPhone(int userPhone) {
        assert userPhone > 0 : "UserPhone should be greater than 0";
        try {
            String phoneString = String.valueOf(userPhone);
            return phoneString.length() == 10 && phoneString.matches("\\d+");
        } catch (Exception e) {
            System.err.println("Exception in checkPhone: " + e.getMessage());
            return false;
        }
    }

    private static boolean checkAge(int userAge) {
        assert userAge > 0 : "UserAge should be greater than 0";
        try {
            return userAge >= 18 && userAge <= 100;
        } catch (Exception e) {
            System.err.println("Exception in checkAge: " + e.getMessage());
            return false;
        }
    }

    private static boolean checkPassword(String userPassword) {
        assert userPassword != null : "UserPassword should not be null";
        try {
            return userPassword.length() >= 8;
        } catch (Exception e) {
            System.err.println("Exception in checkPassword: " + e.getMessage());
            return false;
        }
    }

    public static boolean loginUser(String userName, String userPassword) {
        try {
            return userList.checkUser(userName, userPassword);
        } catch (Exception e) {
            System.err.println("Exception in loginUser: " + e.getMessage());
            return false;
        }
    }
}