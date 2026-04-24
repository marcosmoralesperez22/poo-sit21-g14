package View;

import Controlers.PlanList;
import Controlers.PlanManager;
import Controlers.PlanNode;
import Models.Plan;
import Models.User;

import java.util.List;
import java.util.Scanner;

public class CommandManagerPlan {

    private static PlanManager planManager;
    private static Scanner scanner;

    public CommandManagerPlan() {
        this.planManager = new PlanManager();
        this.scanner = new Scanner(System.in);
    }

    public static void createPlan() {
        assert planManager != null : "PlanManager should not be null";

        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");
            return;
        }
        System.out.println("Ingrese los detalles del nuevo plan:");

        System.out.print("Nombre del plan: ");
        String planName = scanner.nextLine();

        System.out.print("Fecha del plan: ");
        String planDate = scanner.nextLine();

        System.out.print("Lugar del plan: ");
        String planPlace = scanner.nextLine();

        System.out.print("Hora del plan: ");
        String planHour = scanner.nextLine();

        System.out.print("Capacidad del plan: ");
        int planCapacity = scanner.nextInt();
        scanner.nextLine();
        User propietary = CommandManagerUser.getOwnerName();




        planManager.createPlan(planName, planDate, planPlace, planHour, planCapacity, propietary);

        System.out.println("Plan creado exitosamente.");
    }
    public static void listAllPlans() {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");
            return;
        }
        System.out.println("Lista de todos los planes:");

        planManager.getPlanList().listPlans();
    }



public static void deletePlan() {
        if (!CommandManagerUser.isLoggedIn()) {

            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");
            return;
        }
        System.out.println("Ingrese el nombre del plan a eliminar:");
        String planName = scanner.nextLine();

    if (planManager.deletePlan(planName)) {
        System.out.println("Plan eliminado exitosamente.");
    } else {
        System.out.println("El plan no existe en la lista.");
    }

}
   public static void joinPlan() {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: You must be logged in to join a plan.");
            return;
        }

        PlanList.listPlans();

        System.out.println("Enter the name of the plan you want to join:");
        String planName = scanner.nextLine();

        Plan planToJoin = PlanList.getPlan(planName);
        PlanList planList = new PlanList();

        if (planToJoin != null) {
            User loggedInUser = CommandManagerUser.getOwnerName();
           System.out.println(loggedInUser.getUserName());
           PlanList.addParticipant(loggedInUser, planToJoin);
           System.out.println(planToJoin.getPlanName());


            System.out.println("You have joined the plan successfully.");


}
    }

    public static void getPlansDate() {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");
            return;
        }
        System.out.println("PlanName:");
        String name = scanner.nextLine();
        Plan plan =PlanList.getPlansDate(name);
        System.out.println(plan.getPlanDate());


    }

    public static void getPlansCapacitiy() {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");
            return;
        }
        System.out.println("PlanName:");
        String name = scanner.nextLine();
        Plan plan =PlanList.getPlansCapacitiy(name);
        System.out.println(plan.getPlanCapacity());

    }

    public static void getPlansPlace() {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");
            return;
        }
        System.out.println("PlanName:");
        String name = scanner.nextLine();
        Plan plan =PlanList.getPlansPlace(name);
        System.out.println(plan.getPlanPlace());

    }

    public static void listSuscribedPlans() {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");
            return;
        }
        System.out.println("Lista de todos los planes:");

        planManager.getPlanSuscribed();
    }


    public static void leaveSubscribedPlan() {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión para abandonar un plan.");
            return;
        }

        User loggedInUser = CommandManagerUser.getOwnerName();

        planManager.getPlanSuscribed();
    System.out.println("Ingrese el nombre del plan que quieres abandonar:");
    String planName = scanner.nextLine();


    Plan planToLeave = PlanList.getPlanSuscribed(planName);


    System.out.println(planToLeave.getPlanName());
    planManager.leavePlan(planToLeave, loggedInUser);


}
public static void viewCost() {
    if (!CommandManagerUser.isLoggedIn()) {
        System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");

        return;
    }
        User loggedInUser = CommandManagerUser.getOwnerName();
        List<Plan> subscribedPlans = PlanList.getSuscribedPlans();

        if (subscribedPlans.isEmpty()) {
            System.out.println("No estás suscrito a ningún plan actualmente.");
        } else {

            double totalCost = 0.0;
            for (Plan subscribedPlan : subscribedPlans) {
                totalCost += subscribedPlan.calculateTotalCost();
            }
            System.out.println("El costo total de tus planes suscritos es: " + totalCost);
        }
    }
}

