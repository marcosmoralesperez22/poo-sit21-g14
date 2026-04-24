package Controlers;

import Models.Activity;
import Models.Plan;
import Models.User;

public class ActivityManager {
   private static ActivityList activityList;

    public ActivityManager() {
        this.activityList = new ActivityList();
    }

    public static void createActivity(String activityName, String activityDescription, int activityDuration,
                                      double activityCost, int activityCapacity, User propietary) {
        try {
            ActivityNode newActivityNode = new ActivityNode(activityName, activityDescription, activityDuration, activityCost, activityCapacity, propietary);
            activityList.addActivity(newActivityNode);
            activityList.listActivities();
        } catch (Exception e) {
            System.err.println("Exception in createActivity: " + e.getMessage());
        }
    }
}
