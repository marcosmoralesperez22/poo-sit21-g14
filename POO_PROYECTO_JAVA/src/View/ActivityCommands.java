package View;


public enum ActivityCommands {
    CREATE_ACTIVITY(1, "CREATE_ACTIVITY") {
        @Override
        public void execute() {

            CommandManagerActivity.createActivity();

        }
    },

        ADD_ACTIVITY_TO_PLAN(2,"ADD_ACTIVITY_TO_PLAN") {
            @Override
            public void execute () {

                CommandManager.addActivityToPlan();
            }
        };



    private final int numArguments;
    private final String firstArgument;

    ActivityCommands(int numArguments, String firstArgument) {
        this.numArguments = numArguments;
        this.firstArgument = firstArgument;
    }

    public int getNumArguments() {
        return numArguments;
    }

    public String getFirstArgument() {
        return firstArgument;
    }

    public abstract void execute();
}