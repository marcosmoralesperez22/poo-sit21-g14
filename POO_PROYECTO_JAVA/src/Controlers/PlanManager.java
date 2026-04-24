package Controlers;

import Models.Activity;
import Models.Plan;
import Models.User;


import java.util.Scanner;

public class PlanManager {
    private PlanList planList;

    private  Scanner scanner;


    public PlanManager() {
        this.planList = new PlanList();

        this.scanner = new Scanner(System.in);

    }

    public PlanList getPlanList() {
        return planList;
    }

    public void getPlanSuscribed(){
        planList.listSuscribedPlans();
    }




    public void createPlan(String planName, String planDate, String planPlace, String planHour,
                           int planCapacity, User owner) {
        try {
            PlanNode newPlan = new PlanNode(planName, planDate, planPlace, planHour, planCapacity, owner);
            planList.addPlan(newPlan);
        } catch (Exception e) {
            System.err.println("Error creating plan: " + e.getMessage());
        }
    }

    public boolean deletePlan(String plan) {
        return planList.checkPlan(plan);
    }

    public void leavePlan(Plan plan, User user) {
        planList.leavePlan(plan, user);
    }
}