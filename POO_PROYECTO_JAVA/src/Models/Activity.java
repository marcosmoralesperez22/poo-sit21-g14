package Models;

public class Activity {

    private String activityName;
    private String activityDescription;
    private int activityDuration;
    private double activityCost;
    private int activityCapacity;
    User propietary;

    public Activity(String activityName, String activityDescription, int activityDuration, double activityCost, int activityCapacity,User propietary) {
        this.activityName = activityName;
        this.activityDescription = activityDescription;
        this.activityDuration = activityDuration;
        this.activityCost = activityCost;
        this.activityCapacity = activityCapacity;
        this.propietary=propietary;
    }

    public String getActivityName() {
        return activityName;
    }

    public String getActivityDescription() {
        return activityDescription;
    }

    public int getActivityDuration() {
        return activityDuration;
    }

    public double getActivityCost() {
        return activityCost;
    }

    public int getActivityCapacity() {
        return activityCapacity;
    }

    public User getPropietary() {
        return propietary;
    }

}
