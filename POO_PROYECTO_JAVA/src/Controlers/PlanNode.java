package Controlers;

import Models.Plan;
import Models.User;

public class PlanNode extends Plan {

    private PlanNode nextPlan;
    private PlanNode previousPlan;

    public PlanNode(String planName, String planDate, String planPlace, String planHour,
                    int planCapacity, User owner) {
        super(planName, planDate, planPlace, planHour, planCapacity, owner);
    }

    public PlanNode getNextPlan() {
        return nextPlan;
    }

    public void setNextPlan(PlanNode nextPlan) {
        this.nextPlan = nextPlan;
    }

    public Plan getPlan() {
        return new Plan(getPlanName(), getPlanDate(), getPlanPlace(), getPlanHour(), getPlanCapacity(), getOwner());
    }

}