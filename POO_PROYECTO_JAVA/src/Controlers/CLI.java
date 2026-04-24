package Controlers;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;
import View.CommandManager;
import View.CommandManagerActivity;
import View.CommandManagerPlan;
import View.CommandManagerUser;


public class CLI {
    private final Scanner sc;
    private final String EXIT_OPTION = "EXIT";
    private CommandManager commandManager;
    CommandManagerUser userManager = new CommandManagerUser();
    CommandManagerPlan planManager = new CommandManagerPlan();
    CommandManagerActivity activityManager = new CommandManagerActivity();


    public CLI() {
        this.sc = new Scanner(System.in);
        this.commandManager = new CommandManager(userManager, planManager, activityManager, new ArrayList<>());

    }

    public void executeProgram() {
        boolean ok = false;
        String instruction;
        commandManager.initialize();
        commandManager.listAllCommands();

        while (!ok) {
            System.out.print("Ingrese el comando (o EXIT para salir): ");
            instruction = sc.nextLine();

            if (exit(instruction)) {
                ok = true;
            } else {
                commandManager.executeCommand(instruction);
            }
        }
    }

    private boolean exit(String instruction) {
        assert instruction != null : "Instruction should not be null";
        return Objects.equals(instruction, EXIT_OPTION);
    }
}


