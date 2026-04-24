package View;

import Controlers.UserList;
import Controlers.UserManager;
import Controlers.UserNode;
import Models.User;

import java.util.Scanner;

public class CommandManagerUser   {
    static UserManager userManager;
    private static UserNode loggedInUser;
    public CommandManagerUser(){
        this.userManager = new UserManager();
            }
    public static UserNode register() {
        Scanner sc = new Scanner(System.in);
        System.out.println("-Enter user data-");
        System.out.println("Enter username:");
        String Name = sc.nextLine();
        System.out.println("Enter age:");
        int age = Integer.parseInt(sc.nextLine());
        System.out.println("Enter phone number:");
        int tlf = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter password:");
        String password = sc.nextLine();

        UserManager.createUser(Name, age, tlf, password);
         return new UserNode(Name, age, tlf, password);
    }
    public static void login() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su nombre de usuario: ");
        String userName = scanner.nextLine();

        System.out.print("Ingrese su contraseña: ");
        String userPassword = scanner.nextLine();

        UserNode user = new UserNode(userName, 0, 0, userPassword);


        if(userManager.loginUser(userName, userPassword)) {
            System.out.println("Inicio de sesión exitoso");
            loggedInUser = user;
            System.out.println(user.getUserName());
        } else {
            System.out.println("Nombre de usuario o contraseña incorrectos.");
        }

    }

    public static void logout() {
        System.out.println("Sesión cerrada exitosamente");
        System.exit(0);
    }
    public static boolean isLoggedIn() {
        return loggedInUser != null;
    }

public static User getOwnerName(){
        return loggedInUser.getUser();


}
}



