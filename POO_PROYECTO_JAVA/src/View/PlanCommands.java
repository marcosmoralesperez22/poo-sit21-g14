package View;

public enum PlanCommands {
    CREATE_PLAN(2, "CREATE_PLAN") {
        public void execute() {
CommandManagerPlan.createPlan();
        }
    },
    DELETE_PLAN(1, "DELETE_PLAN") {
        public void execute() {
            CommandManagerPlan.deletePlan();

        }
    },
    LIST_PLANS(0, "LIST_PLANS") {
        public void execute() {
        CommandManagerPlan.listAllPlans();
        }
    },
    JOIN_PLAN(1, "JOIN_PLAN") {
        public void execute() {
CommandManagerPlan.joinPlan();
        }
    },
    SUSCRIBE_PLAN(1, "SUSCRIBE_PLAN") {
        public void execute() {
            CommandManagerPlan.listSuscribedPlans();
        }
    },

    LEAVE_PLAN(1, "LEAVE_PLAN") {

        public void execute() {
        CommandManagerPlan.leaveSubscribedPlan();
        }
    },
    GET_PLAN_DATE(1, "GET_PLAN_DATE") {
        public void execute() {
            CommandManagerPlan.getPlansDate();
        }
    },
    GET_PLAN_PLACE(1, "GET_PLAN_PLACE") {
        public void execute() {
            CommandManagerPlan.getPlansPlace();
        }
    },
    GET_PLAN_CAPACITY(1, "GET_PLAN_CAPACITY") {
        public void execute() {
            CommandManagerPlan.getPlansCapacitiy();
        }
    },

    VIEW_COST(0, "VIEW_COST") {
        public void execute() {
            CommandManagerPlan.viewCost();
        }
    };

    private final int numArguments;
    private final String firstArgument;

    PlanCommands(int numArguments, String firstArgument) {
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
