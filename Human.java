package models;

public abstract class Human {
    protected String identityName;
    protected int lifeYears;
    protected boolean isInEducation;

    public Human(String identityName, int lifeYears, boolean isInEducation) {
        this.identityName = identityName;
        this.lifeYears = lifeYears;
        this.isInEducation = isInEducation;
    }

    public Human() {}

    public abstract String getDailyAction();

    public void displayBasicInfo() {
        System.out.println("Identity: " + identityName + ", Age: " + lifeYears);
    }

    public String getIdentityName() { return identityName; }
    public int getLifeYears() { return lifeYears; }
}