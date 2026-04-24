package View;

public abstract class Command {
    protected int numberOfArguments;
    protected String firstArgument;

    public Command(int numberOfArguments, String firstArgument) {
        this.numberOfArguments = numberOfArguments;
        this.firstArgument = firstArgument;
    }

    public String getFirstArgument() {
        return firstArgument;
    }

    public int getNumberOfArguments() {
        return numberOfArguments;
    }

    protected abstract void checkCommand();
    public void execute() {
        checkCommand();
    }
}
