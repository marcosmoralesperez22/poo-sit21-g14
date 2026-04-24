package View;

public class CommandPlan extends Command {
    private PlanCommands planCommand;

    public CommandPlan(int numberOfArguments, String firstArgument) {
        super(numberOfArguments, firstArgument);
        planCommand = PlanCommands.valueOf(firstArgument);
    }

    @Override
    protected void checkCommand() {
        System.out.println("Executing Plan Command with arguments: " + numberOfArguments + ", " + firstArgument);
        planCommand.execute();
    }
}