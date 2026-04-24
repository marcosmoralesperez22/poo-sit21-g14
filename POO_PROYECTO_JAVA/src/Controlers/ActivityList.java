package Controlers;

import Models.Activity;
import java.util.ArrayList;
import java.util.List;

public class ActivityList {
    private static ActivityNode head;
    private static List<ActivityNode> activityList;

    public ActivityList() {
        this.head = null;
        activityList = new ArrayList<>();
    }

    public static Activity getActivity(String activityName) {
        for (ActivityNode activityNode : activityList) {
            assert activityNode != null : "ActivityNode in activityList should not be null";

            if (activityNode.getActivity().getActivityName().equals(activityName)) {
                return activityNode.getActivity();
            }
        }
        return null;
    }

    public void addActivity(ActivityNode newActivityNode) {
        assert newActivityNode != null : "New ActivityNode should not be null";

        newActivityNode.setNextActivity(head);
        head = newActivityNode;
        activityList.add(newActivityNode);
    }

    public static void listActivities() {
        ActivityNode current = head;

        while (current != null) {
            assert current.getActivity() != null : "Activity in ActivityNode should not be null";

            System.out.println("Nombre: " + current.getActivity().getActivityName());
            System.out.println("-----------------------------");
            current = current.getNextActivity();
        }
    }
}