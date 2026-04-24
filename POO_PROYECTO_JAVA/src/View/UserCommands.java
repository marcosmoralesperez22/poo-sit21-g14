package View;

public enum UserCommands {
    LOG_IN(2, "LOG_IN") {
        public void execute() {
            CommandManagerUser.login();

        }
    },
    LOG_OUT(0, "LOG_OUT") {
        public void execute() {
     CommandManagerUser.logout();
        }
    },
    ADD_ACTIVITY_TO_PLAN(3, "ADD_ACTIVITY_TO_PLAN") {
        public void execute() {
            CommandManager.addActivityToPlan();
        }
    },
    CREATE_USER(4, "CREATE_USER") {
        public void execute() {
          CommandManagerUser.register();
        }

    };

    private final int numArguments;
    private final String firstArgument;

    UserCommands(int numArguments, String firstArgument) {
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

