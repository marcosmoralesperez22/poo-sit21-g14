package Models;


import Controlers.ActivityList;

import java.util.ArrayList;
import java.util.List;

public class Plan {

    private String planName;
    private String planDate;
    private String planPlace;
    private String planHour;
    private int planCapacity;
    User owner;
    private List<Activity> activities;
    public Plan(String planName, String planDate, String planPlace, String planHour, int planCapacity, User owner) {
        this.planName = planName;
        this.planDate = planDate;
        this.planPlace = planPlace;
        this.planHour = planHour;
        this.planCapacity = planCapacity;
        this.owner = owner;
        this.activities = new ArrayList<>();
    }
    public void addActivity(Activity activity) {
        activities.add(activity);
    }

    public String getPlanName() {
        return planName;
    }

    public String getPlanDate() {
        return planDate;
    }

    public String getPlanPlace() {
        return planPlace;
    }

    public String getPlanHour() {
        return planHour;
    }

    public int getPlanCapacity() {
        return planCapacity;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public User getOwner() {
        return owner;
    }
    public int calculateTotalTime() {
        int totalTime = 0;
        for (Activity activity : activities) {
            totalTime += activity.getActivityDuration();
        }
        return totalTime;
    }
    public double calculateTotalCost() {
        double totalCost = 0.0;
        for (Activity activity : activities) {
            totalCost += activity.getActivityCost();
        }
        return totalCost;
    }
}