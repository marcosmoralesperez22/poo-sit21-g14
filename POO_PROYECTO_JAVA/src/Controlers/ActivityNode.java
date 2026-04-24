package Controlers;

import Models.Activity;
import Models.User;

public class ActivityNode extends Activity {

    private ActivityNode nextActivity;
    private ActivityNode previousActivity;

    public ActivityNode(String activityName, String activityDescription, int activityDuration,
                        double activityCost, int activityCapacity, User propietary) {
        super(activityName, activityDescription, activityDuration, activityCost, activityCapacity,propietary);
    }

    public Activity getActivity() {

        return new Activity(getActivityName(), getActivityDescription(),getActivityDuration(),getActivityCost(),getActivityCapacity(),getPropietary());
    }
    public ActivityNode getNextActivity() { return nextActivity; }

    public void setNextActivity(ActivityNode nextActivity) { this.nextActivity = nextActivity; }


}