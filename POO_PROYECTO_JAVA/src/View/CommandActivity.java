package View;

public class CommandActivity extends Command {
    private ActivityCommands activityCommand;

    public CommandActivity(int numberOfArguments, String firstArgument, ActivityCommands activityCommand) {
        super(numberOfArguments, firstArgument);
        this.activityCommand = activityCommand;
    }

    @Override
    protected void checkCommand() {
        System.out.println("Executing Activity Command with arguments: " + getNumberOfArguments() + ", " + getFirstArgument());
        activityCommand.execute();
    }
}