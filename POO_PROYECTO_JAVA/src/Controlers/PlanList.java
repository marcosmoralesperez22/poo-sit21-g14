package Controlers;


import Models.Plan;
import Models.User;
import View.CommandManagerUser;

import java.util.ArrayList;
import java.util.List;

public class PlanList {
    private static PlanNode head;
    private static List<PlanNode> planList;
    private static List<User> participants;

    private static List<Plan> suscribedPlans;


    public PlanList() {
        this.head = null;
        this.planList = new ArrayList<>();
        this.participants = new ArrayList<>();
        this.suscribedPlans = new ArrayList<>();
    }

    public static Plan getPlan(String planName) {
        try {
            for (PlanNode planNode : planList) {
                if (planNode.getPlan().getPlanName().equals(planName)) {
                    return planNode.getPlan();
                }
            }
        } catch (Exception e) {
            System.err.println("Exception in getPlan: " + e.getMessage());
        }
        return null;
    }
    public static void addPlan(PlanNode newPlanNode) {
        assert newPlanNode != null : "New PlanNode should not be null";

        try {
            newPlanNode.setNextPlan(head);
            head = newPlanNode;
            planList.add(newPlanNode);
        } catch (Exception e) {
            System.err.println("Exception in addPlan: " + e.getMessage());
        }
    }



    public static void listPlans() {
        try {
            PlanNode current = head;

            while (current != null) {
                System.out.println("Nombre del plan: " + current.getPlanName());
                System.out.println("-----------------------------");

                current = current.getNextPlan();
            }
        } catch (Exception e) {
            System.err.println("Exception in listPlans: " + e.getMessage());
        }
    }

    public static List<Plan> getSuscribedPlans() {
        return suscribedPlans;
    }

    public boolean checkPlan(String planName) {
        try {
            System.out.println("Comprobando el plan: " + planName);
            Plan planLista = getPlan(planName);
            if (planLista != null) {
                System.out.println("Plan encontrado: " + planLista.getPlanName());
            } else {
                System.out.println("Plan no encontrado");
            }
            return planLista != null;
        } catch (Exception e) {
            System.err.println("Exception in checkPlan: " + e.getMessage());
            return false;
        }
    }


    public static void addParticipant(User participant, Plan planSuscrito) {
        assert participant != null : "Participant should not be null";
        assert planSuscrito != null : "PlanSuscrito should not be null";

        try {
            participants.add(participant);
            System.out.println("Usuario añadido a la lista de participantes");
            planSuscrito.setOwner(participant);
            System.out.println("Usuario añadido a la lista");
            suscribedPlans.add(planSuscrito);
        } catch (Exception e) {
            System.err.println("Exception in addParticipant: " + e.getMessage());
        }
    }

    public static void listSuscribedPlans() {
        try {
            for (Plan plan : suscribedPlans) {
                System.out.println("Nombre del plan: " + plan.getPlanName());
                System.out.println("-----------------------------");
            }
        } catch (Exception e) {
            System.err.println("Exception in listSuscribedPlans: " + e.getMessage());
        }
    }

    public void leavePlan(Plan plan, User user) {
        try {
            plan.setOwner(null);
            System.out.println("Has abandonado el plan exitosamente.");
        } catch (Exception e) {
            System.err.println("Exception in leavePlan: " + e.getMessage());
        }
    }

    public static Plan getPlansDate(String planName) {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");
        }
        System.out.println("Lista de todos los planes:");

        Plan planToJoin = PlanList.getPlan(planName);
        return planToJoin;
    }

    public static Plan getPlansCapacitiy(String planName) {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");

        }
        System.out.println("Lista de todos los planes:");

        Plan planToJoin = PlanList.getPlan(planName);
        return planToJoin;
    }

    public static Plan getPlansPlace(String planName) {
        if (!CommandManagerUser.isLoggedIn()) {
            System.out.println("Error: Debes iniciar sesión antes de crear una actividad.");

        }
        System.out.println("Lista de todos los planes:");

        Plan planToJoin = PlanList.getPlan(planName);
        return planToJoin;
    }

    public static Plan getPlanSuscribed(String planSuscribed) {
        try {
            for (Plan plan : suscribedPlans) {
                if (plan.getPlanName().equals(planSuscribed)) {
                    return plan;
                }
            }
        } catch (Exception e) {
            System.err.println("Exception in getPlanSuscribed: " + e.getMessage());
        }
        return null;
    }

    public static List<Plan> getSubscribedPlans() {
        return suscribedPlans;
    }
}


