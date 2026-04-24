package View;

import Controlers.*;
import Models.Activity;
import Models.Plan;
import Models.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class CommandManager {

    private  CommandManagerUser userManager;
    private CommandManagerPlan planManager;
    private CommandManagerActivity activityManager;
    private  List<Command> commands;
private static Scanner scanner;

    public CommandManager(CommandManagerUser userManager, CommandManagerPlan planManager, CommandManagerActivity activityManager,List<Command> commands) {
        this.userManager = userManager;
        this.planManager = planManager;
        this.activityManager = activityManager;
        this.commands = commands;
        scanner = new Scanner(System.in);
    }

    public void executeCommand(String instruction) {
        for (UserCommands userCommand : UserCommands.values()) {
            if (instruction.equals(userCommand.getFirstArgument())) {
                userCommand.execute();

                return;
            }
        }
        for (ActivityCommands activityCommand : ActivityCommands.values()) {
            if (instruction.equals(activityCommand.getFirstArgument())) {
                activityCommand.execute();
                return;
            }
        }

        for(PlanCommands planCommand : PlanCommands.values()) {
            if (instruction.equals(planCommand.getFirstArgument())) {
                planCommand.execute();
                return;
            }
        }
    }

    public  void listAllCommands() {
        System.out.println("Lista de comandos disponibles:");
        for (Command dispatcher : commands) {
            System.out.println(dispatcher.getFirstArgument());
        }
    }

    public static void addActivityToPlan() {
        System.out.println("Ingrese el nombre de la actividad:");
        String activityName = scanner.nextLine();
        System.out.println("Ingrese el nombre del plan:");
        String planName = scanner.nextLine();
        Activity activity =ActivityList.getActivity(activityName);
        Plan plan=PlanList.getPlan(planName);
        plan.addActivity(activity);
    }

    public void initialize() {
        List<Command> Commands = new ArrayList<>();

        commands = Arrays.asList(
                new CommandUser(UserCommands.LOG_IN.getNumArguments(), UserCommands.LOG_IN.getFirstArgument()),
                new CommandUser(UserCommands.LOG_OUT.getNumArguments(), UserCommands.LOG_OUT.getFirstArgument()),
                new CommandUser(UserCommands.CREATE_USER.getNumArguments(), UserCommands.CREATE_USER.getFirstArgument()),
                new CommandActivity(ActivityCommands.CREATE_ACTIVITY.getNumArguments(), ActivityCommands.CREATE_ACTIVITY.getFirstArgument(), ActivityCommands.CREATE_ACTIVITY),
                new CommandPlan(PlanCommands.CREATE_PLAN.getNumArguments(), PlanCommands.CREATE_PLAN.getFirstArgument()),
                new CommandPlan(PlanCommands.DELETE_PLAN.getNumArguments(), PlanCommands.DELETE_PLAN.getFirstArgument()),
                new CommandPlan(PlanCommands.LIST_PLANS.getNumArguments(), PlanCommands.LIST_PLANS.getFirstArgument()),
                new CommandPlan(PlanCommands.JOIN_PLAN.getNumArguments(), PlanCommands.JOIN_PLAN.getFirstArgument()),
                new CommandPlan(PlanCommands.LEAVE_PLAN.getNumArguments(), PlanCommands.LEAVE_PLAN.getFirstArgument()),
                new CommandPlan(PlanCommands.SUSCRIBE_PLAN.getNumArguments(), PlanCommands.SUSCRIBE_PLAN.getFirstArgument()),
                new CommandPlan(PlanCommands.VIEW_COST.getNumArguments(), PlanCommands.VIEW_COST.getFirstArgument()),
                new CommandPlan(PlanCommands.GET_PLAN_PLACE.getNumArguments(), PlanCommands.GET_PLAN_PLACE.getFirstArgument()),
                new CommandPlan(PlanCommands.GET_PLAN_DATE.getNumArguments(), PlanCommands.GET_PLAN_DATE.getFirstArgument()),
                new CommandPlan(PlanCommands.GET_PLAN_CAPACITY.getNumArguments(), PlanCommands.GET_PLAN_CAPACITY.getFirstArgument()),
                new CommandUser(UserCommands.ADD_ACTIVITY_TO_PLAN.getNumArguments(), UserCommands.ADD_ACTIVITY_TO_PLAN.getFirstArgument()

                ));

        UserNode user1 = new UserNode("usuario1", 25, 123456789, "contraseña1");
        UserNode user2 = new UserNode("usuario2", 30, 987654321, "contraseña2");
        UserList.addUser(user1);
        UserList.addUser(user2);
        PlanList.addPlan(new PlanNode("Plan1", "12/12/2020", "Casa", "12:00", 5, user1));
    }

}
