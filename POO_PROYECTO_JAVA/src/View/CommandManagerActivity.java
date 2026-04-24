package View;
import Controlers.ActivityManager;
import Controlers.ActivityNode;
import Controlers.PlanManager;
import Controlers.UserManager;
import Models.User;

import java.util.Scanner;

import static View.CommandManagerUser.userManager;

public class CommandManagerActivity {
 private UserManager userManager;
    private static ActivityManager activityManager;

    private static Scanner scanner;

    public CommandManagerActivity() {
        this.activityManager = new ActivityManager();
        this.userManager = new UserManager();
        this.scanner = new Scanner(System.in);

    }
    public static void createActivity() {

        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");
            return;
        }

        System.out.println("Ingrese el nombre de la actividad:");
        String activityName = scanner.nextLine();

        System.out.println("Ingrese la descripción de la actividad:");
        String activityDescription = scanner.nextLine();

        System.out.println("Ingrese la duración de la actividad (en minutos):");
        int activityDuration = Integer.parseInt(scanner.nextLine());



        System.out.println("Ingrese el costo de la actividad:");
        double activityCost = Double.parseDouble(scanner.nextLine());;

        System.out.println("Ingrese la capacidad de la actividad:");
        int activityCapacity = Integer.parseInt(scanner.nextLine());

        User propietary = CommandManagerUser.getOwnerName();

        ActivityManager.createActivity(activityName, activityDescription, activityDuration, activityCost, activityCapacity, propietary);
        System.out.println("Actividad creada exitosamente!");

    }
}
