package View;

import Models.User;

public class CommandUser extends Command {
    private UserCommands userCommand;
    public CommandUser(int numberOfArguments, String firstArgument){
        super(numberOfArguments,firstArgument);
    }

    @Override
    protected void checkCommand() {
        System.out.println("Executing User Command with arguments: " + numberOfArguments + ", " + firstArgument);
        userCommand.execute();

    }
    public void execute() {
        UserCommands command = UserCommands.valueOf(firstArgument);
     command.execute();
    }

}



